package com.synenko.cardtokenizerservice.datatypes;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.Base64;

/**
 * Class fields described in document "In-app provisioning for Apple Pay.Integration notes by Yevhen.", paragraph 3.5.
 **/
@JsonPropertyOrder({
        "name",
        "encryptedPrimaryAccountNumber",
        "networkName",
        "primaryAccountNumberPrefix",
        "nonce",
        "nonceSignature"
})
public class PlainText {
    private String name;
    private String encryptedPrimaryAccountNumber;
    private String networkName;
    private String primaryAccountNumberPrefix;
    private String nonce;
    private String nonceSignature;

    public PlainText() {
    }

    public PlainText(String name, String encryptedPrimaryAccountNumber, String networkName, String primaryAccountNumberPrefix, String nonce, String nonceSignature) {
        this.name = name;
        this.encryptedPrimaryAccountNumber = new String(Base64.getEncoder().encode(encryptedPrimaryAccountNumber.getBytes()));
        this.networkName = networkName;
        this.primaryAccountNumberPrefix = primaryAccountNumberPrefix;
        this.nonce = nonce;
        this.nonceSignature = nonceSignature;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEncryptedPrimaryAccountNumber() {
        return encryptedPrimaryAccountNumber;
    }

    public void setEncryptedPrimaryAccountNumber(String encryptedPrimaryAccountNumber) {
        this.encryptedPrimaryAccountNumber = encryptedPrimaryAccountNumber;
    }

    public String getNetworkName() {
        return networkName;
    }

    public void setNetworkName(String networkName) {
        this.networkName = networkName;
    }

    public String getPrimaryAccountNumberPrefix() {
        return primaryAccountNumberPrefix;
    }

    public void setPrimaryAccountNumberPrefix(String primaryAccountNumberPrefix) {
        this.primaryAccountNumberPrefix = primaryAccountNumberPrefix;
    }

    public String getNonce() {
        return nonce;
    }

    public void setNonce(String nonce) {
        this.nonce = nonce;
    }

    public String getNonceSignature() {
        return nonceSignature;
    }

    public void setNonceSignature(String nonceSignature) {
        this.nonceSignature = nonceSignature;
    }

    @Override
    public String toString() {
        return "PlainText{" +
                "name='" + name + '\'' +
                ", encryptedPrimaryAccountNumber='" + encryptedPrimaryAccountNumber + '\'' +
                ", networkName='" + networkName + '\'' +
                ", primaryAccountNumberPrefix='" + primaryAccountNumberPrefix + '\'' +
                ", nonce='" + nonce + '\'' +
                ", nonceSignature='" + nonceSignature + '\'' +
                '}';
    }
}

