package com.synenko.cardtokenizerservice;

import com.synenko.cardtokenizerservice.datatypes.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.synenko.cardtokenizerservice.datatypes.*;
import com.synenko.cardtokenizerservice.datatypes.issuedtokens.GetTokenByWalletIDRequest;
import com.synenko.cardtokenizerservice.datatypes.issuedtokens.GetTokenByWalletIDResponse;
import com.synenko.cardtokenizerservice.engine.datacreator.VisaAppleRequest;
import com.synenko.cardtokenizerservice.engine.factory.AppleDataCreatorFactory;
import com.synenko.cardtokenizerservice.engine.factory.GoogleDataCreatorFactory;
import com.synenko.cardtokenizerservice.engine.factory.IssuedTokensCreator;

import java.util.Map;

import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping(value = "/tokenization")
public class TokenizationController {
    private static final Logger logger = LoggerFactory.getLogger(TokenizationController.class);

    private final AppleDataCreatorFactory appleDataCreatorFactory;
    private final GoogleDataCreatorFactory googleDataCreatorFactory;
    private final IssuedTokensCreator issuedTokensCreator;

    public TokenizationController(@Autowired AppleDataCreatorFactory appleDataCreatorFactory,
                                  @Autowired GoogleDataCreatorFactory googleDataCreatorFactory,
                                  @Autowired IssuedTokensCreator issuedTokensCreator) {
        this.appleDataCreatorFactory = appleDataCreatorFactory;
        this.googleDataCreatorFactory = googleDataCreatorFactory;
        this.issuedTokensCreator = issuedTokensCreator;
    }

    @PostMapping("/CreateInAppProvisioningData")
    public ResponseEntity<AppleTokenResponse> generateApplePayload(
            @Validated @RequestBody AppleRequest appleRequest) {
        AppleTokenRequest req = appleRequest.getParams();
        try {
            // expireDate: expiryYear(YY) + expiryMonth(MM) → YYMM
            VisaAppleRequest visaRequest = new VisaAppleRequest(
                    req.getCardholderName(),
                    req.getPan(),
                    req.getExpiryYear() + req.getExpiryMonth(),
                    req.getCertificates().get(1),
                    req.getNonce(),
                    req.getNonceSignature()
            );

            Map<String, String> data = appleDataCreatorFactory
                    .createVisaDataCreator()
                    .run(visaRequest);

            AppleTokenResponse response = new AppleTokenResponse(
                    data.get("encryptedData"),
                    data.get("activationData"),
                    data.get("ephemeralPublicKey"),
                    data.get("authCode"),
                    "0", "");
            return new ResponseEntity<>(response, OK);
        } catch (Exception e) {
            logger.error("Error generating Apple payload", e);
            return new ResponseEntity<>(
                    new AppleTokenResponse("", "", "", "", "100", "Error occurred"),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/CreateOpaquePaymentCard")
    public ResponseEntity<GoogleTokenResponse> generateGooglePayload(
            @Validated @RequestBody GoogleRequest googleRequest) {
        try {
            Map<String, String> data = googleDataCreatorFactory
                    .createVisaDataCreator()
                    .run(null); // Google request пока не реализован
            GoogleTokenResponse response = new GoogleTokenResponse(
                    data.get("opaqueBody"), data.get("code"), "");
            return new ResponseEntity<>(response, OK);
        } catch (Exception e) {
            logger.error("Error generating Google payload", e);
            return new ResponseEntity<>(
                    new GoogleTokenResponse("", "100", "Error occurred"),
                    HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/getTokenByWalletId")
    public ResponseEntity<GetTokenByWalletIDResponse> getTokenByWalletID(
            @RequestBody GetTokenByWalletIDRequest request) {
        logger.debug("{}", request);
        return new ResponseEntity<>(issuedTokensCreator.run(), OK);
    }
}
