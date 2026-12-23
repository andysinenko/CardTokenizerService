package com.synenko.cardtokenizerservice.engine.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.synenko.cardtokenizerservice.engine.DataCreatorFactory;
import com.synenko.cardtokenizerservice.engine.datacreator.McAppleDataCreator;
import com.synenko.cardtokenizerservice.engine.datacreator.VisaAppleDataCreator;

@Service
public class AppleDataCreatorFactory implements DataCreatorFactory {
    @Autowired
    VisaAppleDataCreator visaAppleDataCreator;

    @Autowired
    McAppleDataCreator mcAppleDataCreator;

    @Override
    public McAppleDataCreator createMcDataCreator() {
        return mcAppleDataCreator;
    }

    @Override
    public VisaAppleDataCreator createVisaDataCreator() {
        return visaAppleDataCreator;
    }
}
