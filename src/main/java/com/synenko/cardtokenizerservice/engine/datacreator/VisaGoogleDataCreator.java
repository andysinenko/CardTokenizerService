package com.synenko.cardtokenizerservice.engine.datacreator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.synenko.cardtokenizerservice.engine.ProvisioningRequest;
import com.synenko.cardtokenizerservice.engine.VisaDataCreator;

import java.util.Map;

/**
 * Заглушка для Google Pay — будет реализована позже.
 */
@Service
public class VisaGoogleDataCreator implements VisaDataCreator {
    private static final Logger logger = LoggerFactory.getLogger(VisaGoogleDataCreator.class);

    @Override
    public Map<String, String> run(ProvisioningRequest request) throws Exception {
        // TODO: реализовать Google Pay провижининг
        String opaqueBody = "eyJhbGciOiJBMjU2R0NNS1ciLCJpdiI6IjQ1TTB4SjV4X0h2ekRadDUiLCJ0YWciOiJpWWZZakF1d0wtYUtSdmprek5WZUtRIiwiZW5jIjoiQTI1NkdDTSIsInR5cCI6IkpPU0UifQ";
        return Map.of("opaqueBody", opaqueBody, "code", "0");
    }
}
