package com.synenko.cardtokenizerservice.datatypes;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class AppleRequest implements Serializable {
    private static final long serialVersionUID = -3266452530634614685L;
    @JsonProperty("Params")
    private AppleTokenRequest params;

    public AppleTokenRequest getParams() {
        return params;
    }

    public void setParams(AppleTokenRequest params) {
        this.params = params;
    }

    @Override
    public String toString() {
        return "TokenRequest{" +
                "params=" + params +
                '}';
    }
}
