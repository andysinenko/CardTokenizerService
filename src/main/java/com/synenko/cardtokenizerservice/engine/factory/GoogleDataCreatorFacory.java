package com.synenko.cardtokenizerservice.engine.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.synenko.cardtokenizerservice.engine.DataCreatorFactory;
import com.synenko.cardtokenizerservice.engine.McDataCreator;
import com.synenko.cardtokenizerservice.engine.VisaDataCreator;

@Service
public class GoogleDataCreatorFacory implements DataCreatorFactory {
    @Autowired
    McDataCreator mcGoogleDataCreator;

    @Autowired
    VisaDataCreator visaGoogleDataCreator;

    @Override
    public McDataCreator createMcDataCreator() {
        return mcGoogleDataCreator;
    }

    @Override
    public VisaDataCreator createVisaDataCreator() {
        return visaGoogleDataCreator;
    }
}
