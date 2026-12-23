package com.synenko.cardtokenizerservice.crypto.x509;

import java.security.AlgorithmConstraints;
import java.security.AlgorithmParameters;
import java.security.CryptoPrimitive;
import java.security.Key;
import java.security.interfaces.RSAKey;
import java.util.Set;

public class PKIXCertPathExtensionsConstraints implements AlgorithmConstraints {
    public boolean permits(Set<CryptoPrimitive> primitives, String algorithm, AlgorithmParameters parameters) {
        return permits(primitives, algorithm, null, parameters);
    }

    public boolean permits(Set<CryptoPrimitive> primitives, Key key) {
        return permits(primitives, null, key, null);
    }

    public boolean permits(Set<CryptoPrimitive> primitives, String algorithm, Key key, AlgorithmParameters parameters) {
        if (algorithm == null) algorithm = key.getAlgorithm();

        return true;
    }
}
