package com.synenko.cardtokenizerservice.datatypes.issuedtokens;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.UUID;

@JsonPropertyOrder({"requestID", "clientWalletAccountId", "clientWalletProvider"})
public class GetTokenByWalletIDRequest {
    private String requestID;
    private String clientWalletAccountId;
    private String clientWalletProvider;

    public GetTokenByWalletIDRequest() {
        requestID = UUID.randomUUID().toString();
    }

    public GetTokenByWalletIDRequest(String clientWalletAccountId, String clientWalletProvider) {
        requestID = UUID.randomUUID().toString();
        this.clientWalletAccountId = clientWalletAccountId;
        this.clientWalletProvider = clientWalletProvider;
    }

    public String getRequestID() {
        return requestID;
    }

    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }

    public String getClientWalletAccountId() {
        return clientWalletAccountId;
    }

    public void setClientWalletAccountId(String clientWalletAccountId) {
        this.clientWalletAccountId = clientWalletAccountId;
    }

    public String getClientWalletProvider() {
        return clientWalletProvider;
    }

    public void setClientWalletProvider(String clientWalletProvider) {
        this.clientWalletProvider = clientWalletProvider;
    }

    @Override
    public String toString() {
        return "GetTokenByWalletIDRequest{" +
                "requestID='" + requestID + '\'' +
                ", clientWalletAccountId='" + clientWalletAccountId + '\'' +
                ", clientWalletProvider='" + clientWalletProvider + '\'' +
                '}';
    }
}
