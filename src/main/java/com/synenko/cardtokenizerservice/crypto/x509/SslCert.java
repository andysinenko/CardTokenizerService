package com.synenko.cardtokenizerservice.crypto.x509;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.*;
import java.util.*;

/**
 * Утилитный класс для работы с X.509 сертификатами.
 * Создавать через конструктор или фабричный метод fromBase64().
 * Не является Spring-бином — stateless использование.
 */
public class SslCert {
    private static final Logger logger = LoggerFactory.getLogger(SslCert.class);

    private final X509Certificate certificate;

    public SslCert(byte[] certEncoded) throws CertificateException {
        this.certificate = parse(new ByteArrayInputStream(certEncoded));
    }

    public SslCert(InputStream inputStream) throws CertificateException, IOException {
        try {
            this.certificate = parse(inputStream);
        } finally {
            inputStream.close();
        }
    }

    /**
     * Фабричный метод — создаёт SslCert из Base64-строки (формат Apple Pay).
     */
    public static SslCert fromBase64(String certBase64) throws CertificateException {
        String cleaned = certBase64.replaceAll("\\s", "");
        byte[] certBytes = Base64.getDecoder().decode(cleaned);
        return new SslCert(certBytes);
    }

    private static X509Certificate parse(InputStream is) throws CertificateException {
        return (X509Certificate) CertificateFactory
                .getInstance("X.509")
                .generateCertificate(is);
    }

    public byte[] getPublicKeyEncoded() {
        return certificate.getPublicKey().getEncoded();
    }

    public PublicKey getPublicKey() {
        return certificate.getPublicKey();
    }

    public byte[] getFingerprint() throws NoSuchAlgorithmException, CertificateEncodingException {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        md.update(certificate.getEncoded());
        return md.digest();
    }

    public void validateCertificate(Certificate cert, List<Certificate> parentCertificates)
            throws CertificateException,
                   CertPathValidatorException,
                   NoSuchAlgorithmException,
                   java.security.InvalidAlgorithmParameterException {

        Set<String> criticalExtensions = ((X509Certificate) cert).getCriticalExtensionOIDs();

        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        CertPath certPath = cf.generateCertPath(List.of(cert));

        Set<TrustAnchor> trustAnchors = new HashSet<>();
        for (Certificate parent : parentCertificates) {
            trustAnchors.add(new TrustAnchor((X509Certificate) parent, null));
        }

        CertPathBuilder cpb = CertPathBuilder.getInstance("PKIX");
        PKIXRevocationChecker rc = (PKIXRevocationChecker) cpb.getRevocationChecker();
        rc.setOptions(EnumSet.of(
                PKIXRevocationChecker.Option.PREFER_CRLS,
                PKIXRevocationChecker.Option.ONLY_END_ENTITY,
                PKIXRevocationChecker.Option.NO_FALLBACK
        ));

        PKIXParameters params = new PKIXParameters(trustAnchors);
        params.setRevocationEnabled(true);
        params.addCertPathChecker(rc);
        params.addCertPathChecker(new PKIXCertPathExtensionsChecker(criticalExtensions));

        CertPathValidator validator = CertPathValidator.getInstance("PKIX");
        PKIXCertPathValidatorResult result =
                (PKIXCertPathValidatorResult) validator.validate(certPath, params);
        logger.info("Certificate validated: {}", result);
    }

    public X509Certificate getCertificate() {
        return certificate;
    }
}
