package com.synenko.cardtokenizerservice.engine.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.synenko.cardtokenizerservice.engine.DataCreatorFactory;
import com.synenko.cardtokenizerservice.engine.McDataCreator;
import com.synenko.cardtokenizerservice.engine.VisaDataCreator;
import com.synenko.cardtokenizerservice.engine.datacreator.McGoogleDataCreator;
import com.synenko.cardtokenizerservice.engine.datacreator.VisaGoogleDataCreator;

@Service
public class GoogleDataCreatorFactory implements DataCreatorFactory {

    private final McGoogleDataCreator mcGoogleDataCreator;
    private final VisaGoogleDataCreator visaGoogleDataCreator;

    public GoogleDataCreatorFactory(@Autowired McGoogleDataCreator mcGoogleDataCreator,
                                    @Autowired VisaGoogleDataCreator visaGoogleDataCreator) {
        this.mcGoogleDataCreator = mcGoogleDataCreator;
        this.visaGoogleDataCreator = visaGoogleDataCreator;
    }

    @Override
    public McDataCreator createMcDataCreator() {
        return mcGoogleDataCreator;
    }

    @Override
    public VisaDataCreator createVisaDataCreator() {
        return visaGoogleDataCreator;
    }
}
