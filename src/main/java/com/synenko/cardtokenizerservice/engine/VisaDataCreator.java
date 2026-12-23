package com.synenko.cardtokenizerservice.engine;

import java.util.Map;

public interface VisaDataCreator {
    Map<String, String> run(ProvisioningRequest request) throws Exception;
}
