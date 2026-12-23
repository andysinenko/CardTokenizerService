package com.synenko.cardtokenizerservice.datatypes.issuedtokens;

public class CardAndToken {
    private String cardId;
    private String cardGUID;
    private String tokenReferenceId;

    public CardAndToken() {
    }

    public CardAndToken(String cardId, String cardGUID, String tokenReferenceId) {
        this.cardId = cardId;
        this.cardGUID = cardGUID;
        this.tokenReferenceId = tokenReferenceId;
    }

    public String getCardId() {
        return cardId;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public String getCardGUID() {
        return cardGUID;
    }

    public void setCardGUID(String cardGUID) {
        this.cardGUID = cardGUID;
    }

    public String getTokenReferenceId() {
        return tokenReferenceId;
    }

    public void setTokenReferenceId(String tokenReferenceId) {
        this.tokenReferenceId = tokenReferenceId;
    }

    @Override
    public String toString() {
        return "CardAndToken{" +
                "cardId='" + cardId + '\'' +
                ", cardGUID='" + cardGUID + '\'' +
                ", tokenReferenceId='" + tokenReferenceId + '\'' +
                '}';
    }
}
