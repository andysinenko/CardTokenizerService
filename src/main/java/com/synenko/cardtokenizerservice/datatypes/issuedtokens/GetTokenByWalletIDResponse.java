package com.synenko.cardtokenizerservice.datatypes.issuedtokens;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class GetTokenByWalletIDResponse {
    @JsonProperty("cardAndToken")
    private List<CardAndToken> cardAndTokenList = new ArrayList<>();

    public List<CardAndToken> getCardAndTokenList() {
        return cardAndTokenList;
    }

    public void setCardAndTokenList(List<CardAndToken> cardAndTokenList) {
        this.cardAndTokenList = cardAndTokenList;
    }
}

