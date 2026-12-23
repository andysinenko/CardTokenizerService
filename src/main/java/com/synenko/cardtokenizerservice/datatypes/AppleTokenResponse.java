package com.synenko.cardtokenizerservice.datatypes;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"encryptedPassData", "activationData", "ephemeralPublicKey", "authcode", "code", "errorMessage"})
public class AppleTokenResponse extends TokenResponse {
    private String encryptedPassData;
    private String activationData;
    private String ephemeralPublicKey;
    private String authcode;

    public AppleTokenResponse() {
    }

    public AppleTokenResponse(String encryptedPassData, String activationData, String ephemeralPublicKey, String authcode, String code, String errorMessage) {
        super(code, errorMessage);
        this.encryptedPassData = encryptedPassData;
        this.activationData = activationData;
        this.ephemeralPublicKey = ephemeralPublicKey;
        this.authcode = authcode;
    }

    public String getEncryptedPassData() {
        return encryptedPassData;
    }

    public void setEncryptedPassData(String encryptedPassData) {
        this.encryptedPassData = encryptedPassData;
    }

    public String getActivationData() {
        return activationData;
    }

    public void setActivationData(String activationData) {
        this.activationData = activationData;
    }

    public String getEphemeralPublicKey() {
        return ephemeralPublicKey;
    }

    public void setEphemeralPublicKey(String ephemeralPublicKey) {
        this.ephemeralPublicKey = ephemeralPublicKey;
    }

    public String getAuthcode() {
        return authcode;
    }

    public void setAuthcode(String authcode) {
        this.authcode = authcode;
    }

    @Override
    public String toString() {
        return "AppleTokenResponse{" +
                "encryptedPassData='" + encryptedPassData + '\'' +
                ", activationData='" + activationData + '\'' +
                ", ephemeralPublicKey='" + ephemeralPublicKey + '\'' +
                ", authcode='" + authcode + '\'' +
                "} " + super.toString();
    }
}
