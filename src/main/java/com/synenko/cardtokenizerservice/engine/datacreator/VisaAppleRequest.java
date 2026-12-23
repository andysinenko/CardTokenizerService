package com.synenko.cardtokenizerservice.engine.datacreator;

import com.synenko.cardtokenizerservice.engine.ProvisioningRequest;

/**
 * Immutable request для Apple Pay провижининга.
 */
public record VisaAppleRequest(
        String cardholderName,
        String pan,
        String expireDate,       // 4 символа: YYMM
        String certificateBase64,
        String nonce,            // Base64
        String nonceSignature    // Base64
) implements ProvisioningRequest {
    public VisaAppleRequest {
        if (pan == null || pan.length() < 10)
            throw new IllegalArgumentException("pan must be at least 10 characters");
        if (expireDate == null || expireDate.length() != 4)
            throw new IllegalArgumentException("expireDate must be 4 characters (YYMM)");
        if (certificateBase64 == null || certificateBase64.isBlank())
            throw new IllegalArgumentException("certificateBase64 is required");
        if (nonce == null || nonce.isBlank())
            throw new IllegalArgumentException("nonce is required");
        if (nonceSignature == null || nonceSignature.isBlank())
            throw new IllegalArgumentException("nonceSignature is required");
    }
}
