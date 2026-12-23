package com.synenko.cardtokenizerservice.datatypes;

import java.io.Serializable;

public class GoogleTokenRequest implements Serializable {
    private static final long serialVersionUID = 4967448821193918265L;

    private String requestId;

    private String pan;

    private String expiryMonth;

    private String expiryYear;

    private String cardholderName;

    private String ips;

    private String country;

    private String intent;

    private String clientWalletProvider;

    private String clientWalletAccountID;

    private String clientDeviceID;

    private String clientAppID;
    private String isIDnV;

    public GoogleTokenRequest() {
    }

    public GoogleTokenRequest(String requestId,
                              String pan,
                              String expiryMonth,
                              String expiryYear,
                              String cardholderName,
                              String ips,
                              String country,
                              String intent,
                              String clientWalletProvider,
                              String clientWalletAccountID,
                              String clientDeviceID,
                              String clientAppID,
                              String isIDnV) {
        this.requestId = requestId;
        this.pan = pan;
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.cardholderName = cardholderName;
        this.ips = ips;
        this.country = country;
        this.intent = intent;
        this.clientWalletProvider = clientWalletProvider;
        this.clientWalletAccountID = clientWalletAccountID;
        this.clientDeviceID = clientDeviceID;
        this.clientAppID = clientAppID;
        this.isIDnV = isIDnV;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getIntent() {
        return intent;
    }

    public void setIntent(String intent) {
        this.intent = intent;
    }

    public String getClientWalletProvider() {
        return clientWalletProvider;
    }

    public void setClientWalletProvider(String clientWalletProvider) {
        this.clientWalletProvider = clientWalletProvider;
    }

    public String getClientWalletAccountID() {
        return clientWalletAccountID;
    }

    public void setClientWalletAccountID(String clientWalletAccountID) {
        this.clientWalletAccountID = clientWalletAccountID;
    }

    public String getClientDeviceID() {
        return clientDeviceID;
    }

    public void setClientDeviceID(String clientDeviceID) {
        this.clientDeviceID = clientDeviceID;
    }

    public String getClientAppID() {
        return clientAppID;
    }

    public void setClientAppID(String clientAppID) {
        this.clientAppID = clientAppID;
    }

    public String getIsIDnV() {
        return isIDnV;
    }

    public void setIsIDnV(String isIDnV) {
        this.isIDnV = isIDnV;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getExpiryMonth() {
        return expiryMonth;
    }

    public void setExpiryMonth(String expiryMonth) {
        this.expiryMonth = expiryMonth;
    }

    public String getExpiryYear() {
        return expiryYear;
    }

    public void setExpiryYear(String expiryYear) {
        this.expiryYear = expiryYear;
    }

    public String getCardholderName() {
        return cardholderName;
    }

    public void setCardholderName(String cardholderName) {
        this.cardholderName = cardholderName;
    }

    public String getIps() {
        return ips;
    }

    public void setIps(String ips) {
        this.ips = ips;
    }

    @Override
    public String toString() {
        return "GoogleTokenRequest{" +
                "requestId='" + requestId + '\'' +
                ", pan='" + pan + '\'' +
                ", expiryMonth='" + expiryMonth + '\'' +
                ", expiryYear='" + expiryYear + '\'' +
                ", cardholderName='" + cardholderName + '\'' +
                ", ips='" + ips + '\'' +
                ", country='" + country + '\'' +
                ", intent='" + intent + '\'' +
                ", clientWalletProvider='" + clientWalletProvider + '\'' +
                ", clientWalletAccountID='" + clientWalletAccountID + '\'' +
                ", clientDeviceID='" + clientDeviceID + '\'' +
                ", clientAppID='" + clientAppID + '\'' +
                ", isIDnV='" + isIDnV + '\'' +
                '}';
    }
}
