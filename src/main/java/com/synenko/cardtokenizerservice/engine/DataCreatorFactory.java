package com.synenko.cardtokenizerservice.engine;

public interface DataCreatorFactory {
    McDataCreator createMcDataCreator();
    VisaDataCreator createVisaDataCreator();
}
