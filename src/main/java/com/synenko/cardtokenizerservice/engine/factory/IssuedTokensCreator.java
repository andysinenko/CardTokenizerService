package com.synenko.cardtokenizerservice.engine.factory;

import org.springframework.stereotype.Service;
import com.synenko.cardtokenizerservice.datatypes.issuedtokens.CardAndToken;
import com.synenko.cardtokenizerservice.datatypes.issuedtokens.GetTokenByWalletIDResponse;

@Service
public class IssuedTokensCreator {
    public GetTokenByWalletIDResponse run() {
        GetTokenByWalletIDResponse response = new GetTokenByWalletIDResponse();
        response.getCardAndTokenList().add(new CardAndToken("TcyC8pQM8Zyx", "RQPcVLrNfY1U", "DNITHE000302000200024700"));
        response.getCardAndTokenList().add(new CardAndToken("3uJX0SMND66j", "uEgw4TKqtDSf", "DNITHE000302000200026417"));
        response.getCardAndTokenList().add(new CardAndToken("HBdnhMTV409m", "bixa5ZNj69yC", "DNITHE000302000200024701"));
        return response;
    }
}
