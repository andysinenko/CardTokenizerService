package com.synenko.cardtokenizerservice.engine.datacreator;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.synenko.cardtokenizerservice.crypto.Util;
import com.synenko.cardtokenizerservice.crypto.asymmetric.Ecdh;
import com.synenko.cardtokenizerservice.crypto.symmetric.Aes;
import com.synenko.cardtokenizerservice.crypto.symmetric.TripleDes;
import com.synenko.cardtokenizerservice.crypto.x509.SslCert;
import com.synenko.cardtokenizerservice.datatypes.PlainText;
import com.synenko.cardtokenizerservice.engine.ProvisioningRequest;
import com.synenko.cardtokenizerservice.engine.VisaDataCreator;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
public class VisaAppleDataCreator implements VisaDataCreator {
    private static final Logger logger = LoggerFactory.getLogger(VisaAppleDataCreator.class);
    private static final String DELIMITER = "-";

    private static final String ACTIVATION_DATA_TYPE = "MBPAC";
    private static final String ACTIVATION_DATA_VERSION = "1";
    private static final String ACTIVATION_DATA_KEYSCHEME = "FK";
    private static final String ACTIVATION_DATA_ALGORITHM = "TDEA";
    private static final String PROVISIONING_DATA_TYPE = "MBPAD";
    private static final String PROVISIONING_DATA_VERSION = "1";
    private static final String PROVISIONING_DATA_KEYSCHEME = "FK";
    private static final String PROVISIONING_DATA_EPHEMERAL_KEY = "";
    private static final String PROVISIONING_DATA_ALGORITHM = "TDEA";
    private static final String NETWORK_NAME = "Visa";

    private final TripleDes tripleDES;
    private final String keyIdentifier;

    public VisaAppleDataCreator(@Autowired TripleDes tripleDES,
                                @Value("${keysetidentifier}") String keyIdentifier) {
        this.tripleDES = tripleDES;
        this.keyIdentifier = keyIdentifier;
    }

    @Override
    public Map<String, String> run(ProvisioningRequest provisioningRequest) throws Exception {
        if (!(provisioningRequest instanceof VisaAppleRequest request)) {
            throw new IllegalArgumentException("Expected VisaAppleRequest, got: "
                    + provisioningRequest.getClass().getSimpleName());
        }

        Ecdh ecdh = new Ecdh(SslCert.fromBase64(request.certificateBase64()).getPublicKeyEncoded());
        byte[] sharedSecret = ecdh.getSharedSecret();

        Aes aes = new Aes(sharedSecret);
        try {
            String mbpadData = createMbpad(createMbpadPayload(request));
            String panPrefix = request.pan().substring(0, 10);

            PlainText plainText = new PlainText(
                    request.cardholderName(), mbpadData, NETWORK_NAME, panPrefix,
                    fromBase64ToHex(request.nonce()),
                    fromBase64ToHex(request.nonceSignature())
            );

            String passData = toJson(plainText);
            logger.debug("passData = {}", passData);

            String authCode = generateAuthcode();
            String mbpacData = createMbpac(request.nonce(), authCode);
            Map<String, String> result = createEncryptedData(mbpacData, passData, aes, ecdh);
            result.put("authCode", authCode);
            return result;
        } finally {
            aes.clear();
        }
    }

    private String toJson(PlainText plainText) {
        try {
            return new ObjectMapper().writeValueAsString(plainText);
        } catch (JsonProcessingException e) {
            logger.error("Error serializing PlainText", e);
            throw new RuntimeException("Failed to serialize PlainText", e);
        }
    }

    private String createMbpad(String payload) throws Exception {
        logger.debug("MBPAD payload: {}", payload);
        String encrypted = encryptWith3Des(payload);
        String result = String.join(DELIMITER,
                PROVISIONING_DATA_TYPE, PROVISIONING_DATA_VERSION,
                PROVISIONING_DATA_KEYSCHEME, keyIdentifier,
                PROVISIONING_DATA_EPHEMERAL_KEY, PROVISIONING_DATA_ALGORITHM, encrypted);
        logger.debug("MBPAD: {}", result);
        return result;
    }

    private String createMbpac(String nonce, String authCode) throws Exception {
        String data = "nonce=" + nonce + ";authcode=" + authCode;
        logger.debug("MBPAC data for encryption: {}", data);
        String encrypted = encryptWith3Des(data);
        String result = String.join(DELIMITER,
                ACTIVATION_DATA_TYPE, ACTIVATION_DATA_VERSION,
                ACTIVATION_DATA_KEYSCHEME, keyIdentifier,
                PROVISIONING_DATA_EPHEMERAL_KEY, ACTIVATION_DATA_ALGORITHM, encrypted);
        logger.debug("MBPAC: {}", result);
        return result;
    }

    private String encryptWith3Des(String data) throws Exception {
        byte[] encrypted = tripleDES.encryptDecrypt(data.getBytes(StandardCharsets.UTF_8), Cipher.ENCRYPT_MODE);
        return Util.byteArrayToHexString(encrypted);
    }

    private String generateAuthcode() {
        byte[] bytes = new byte[3];
        try {
            SecureRandom.getInstance("SHA1PRNG").nextBytes(bytes);
        } catch (NoSuchAlgorithmException e) {
            logger.warn("SHA1PRNG not available, falling back to default SecureRandom", e);
            new SecureRandom().nextBytes(bytes);
        }
        return Util.byteArrayToHexString(bytes);
    }

    private Map<String, String> createEncryptedData(String mbpac, String passData,
                                                     Aes aes, Ecdh ecdh) throws Exception {
        byte[] passDataEncrypted = aes.encrypt(passData.getBytes(StandardCharsets.UTF_8));
        String activationData = Base64.getEncoder().encodeToString(mbpac.getBytes(StandardCharsets.UTF_8));
        String encryptedData = Base64.getEncoder().encodeToString(passDataEncrypted);
        String ephemeralPublicKey = Base64.getEncoder().encodeToString(ecdh.getEphemeralPublicKey());

        logger.debug("activationData = {}", activationData);
        logger.debug("encryptedData (hex) = {}", Util.byteArrayToHexString(passDataEncrypted));
        logger.debug("ephemeralPublicKey = {}", ephemeralPublicKey);

        Map<String, String> map = new HashMap<>();
        map.put("activationData", activationData);
        map.put("encryptedData", encryptedData);
        map.put("ephemeralPublicKey", ephemeralPublicKey);
        return map;
    }

    private String createMbpadPayload(VisaAppleRequest request) {
        String year = request.expireDate().substring(0, 2);
        String month = request.expireDate().substring(2);
        return "pan=" + request.pan()
                + ";expiry=" + month + year + ";"
                + "datetime=" + currentGmtDateTime();
    }

    private String currentGmtDateTime() {
        return ZonedDateTime.now(ZoneId.of("GMT"))
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }

    private String fromBase64ToHex(String base64String) {
        return Util.byteArrayToHexString(Base64.getDecoder().decode(base64String)).toLowerCase();
    }
}
