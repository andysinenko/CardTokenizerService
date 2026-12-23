package com.synenko.cardtokenizerservice.crypto.x509;

import java.security.cert.PKIXCertPathChecker;
import java.util.Set;

import java.security.AlgorithmConstraints;
import java.security.CryptoPrimitive;
import java.security.Key;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;

public class PKIXCertPathExtensionsChecker extends PKIXCertPathChecker {
    private Set<String> extensions = new HashSet<>();
    private final static Set<CryptoPrimitive> SIGNATURE_PRIMITIVE_SET = EnumSet.of(CryptoPrimitive.SIGNATURE);

    public PKIXCertPathExtensionsChecker(Set<String> extensions) {
        this.extensions = extensions;
    }

    public void init(boolean forward) throws CertPathValidatorException {
    }

    public boolean isForwardCheckingSupported() {
        return true;
    }

    public Set<String> getSupportedExtensions() {
        return extensions;
    }

    public void check(Certificate cert, Collection<String> unresolvedCritExts) throws CertPathValidatorException {
        X509Certificate c = (X509Certificate) cert;
        String sa = c.getSigAlgName();
        Key key = c.getPublicKey();

        AlgorithmConstraints constraints = new PKIXCertPathExtensionsConstraints();
        unresolvedCritExts.clear();
        if (constraints.permits(SIGNATURE_PRIMITIVE_SET, sa, null) == false) {
            //throw new CertPathValidatorException("Forbidden algorithm: " + sa);
        }

        if (constraints.permits(SIGNATURE_PRIMITIVE_SET, key) == false) {
            //throw new CertPathValidatorException("Forbidden key: " + key);
        }
    }
}
