package com.synenko.cardtokenizerservice.datatypes;

import java.io.Serializable;
import java.util.List;

public class AppleTokenRequest implements Serializable {
    private static final long serialVersionUID = -5420992131401441101L;

   
    private String requestId;
   
   //@Size(min = 13, max = 19)
    private String pan;
   
   //@Size(min = 2, max = 2)
    private String expiryMonth;
   
   //@Size(min = 2, max = 2)
    private String expiryYear;
   
   //@Size(min = 1, max = 20)
    private String cardholderName;
   
   //@Size(min = 1, max = 1)
    private String ips;
   
    private String nonce;
   
    private String nonceSignature;
   
    private List<String> certificates;

    public AppleTokenRequest() {
    }

    public AppleTokenRequest(String requestId,
                             String pan,
                             String expiryMonth,
                             String expiryYear,
                             String cardholderName,
                             String ips,
                             String nonce,
                             String nonceSignature,
                             List<String> certificates) {
        this.requestId = requestId;
        this.pan = pan;
        this.expiryMonth = expiryMonth;
        this.expiryYear = expiryYear;
        this.cardholderName = cardholderName;
        this.ips = ips;
        this.nonce = nonce;
        this.nonceSignature = nonceSignature;
        this.certificates = certificates;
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

    public List<String> getCertificates() {
        return certificates;
    }

    public void setCertificates(List<String> certificates) {
        this.certificates = certificates;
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
        return "AppleTokenRequest{" +
                "requestId='" + requestId + '\'' +
                ", pan='" + pan + '\'' +
                ", expiryMonth='" + expiryMonth + '\'' +
                ", expiryYear='" + expiryYear + '\'' +
                ", cardholderName='" + cardholderName + '\'' +
                ", ips='" + ips + '\'' +
                ", nonce='" + nonce + '\'' +
                ", nonceSignature='" + nonceSignature + '\'' +
                ", certificates=" + certificates +
                '}';
    }
}
