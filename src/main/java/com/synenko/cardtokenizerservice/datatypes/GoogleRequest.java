package com.synenko.cardtokenizerservice.datatypes;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class GoogleRequest implements Serializable {
    private static final long serialVersionUID = -2276029583796106935L;

    @JsonProperty("Params")
    private GoogleTokenRequest params;

    public GoogleTokenRequest getParams() {
        return params;
    }

    public void setParams(GoogleTokenRequest params) {
        this.params = params;
    }

    @Override
    public String toString() {
        return "TokenRequest{" +
                "params=" + params +
                '}';
    }
}
