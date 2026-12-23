package com.synenko.cardtokenizerservice.datatypes;

public abstract class TokenResponse {
    private String code ;
    private String errorMessage ;

    public TokenResponse() {
    }

    public TokenResponse(String code, String errorMessage) {
        this.code = code;
        this.errorMessage = errorMessage;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return "TokenResponse{" +
                "code='" + code + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }
}
