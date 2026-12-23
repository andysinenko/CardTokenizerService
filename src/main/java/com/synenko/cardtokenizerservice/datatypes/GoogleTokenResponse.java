package com.synenko.cardtokenizerservice.datatypes;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"opaqueBody", "code", "errorMessage"})
public class GoogleTokenResponse extends TokenResponse {
    private String opaqueBody ;

    public GoogleTokenResponse() {
        super();
    }

    public GoogleTokenResponse(String opaqueBody, String code, String errorMessage) {
        super(code, errorMessage);
        this.opaqueBody = opaqueBody;
    }

    public String getOpaqueBody() {
        return opaqueBody;
    }

    public void setOpaqueBody(String opaqueBody) {
        this.opaqueBody = opaqueBody;
    }

    @Override
    public String toString() {
        return "GoogleTokenResponse{" +
                "opaqueBody='" + opaqueBody + '\'' +
                "} " + super.toString();
    }
}
