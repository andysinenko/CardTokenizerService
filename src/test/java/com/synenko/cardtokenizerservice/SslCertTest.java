package com.synenko.cardtokenizerservice;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import com.synenko.cardtokenizerservice.crypto.Util;
import com.synenko.cardtokenizerservice.crypto.x509.SslCert;

import java.io.FileInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateFactory;
import java.security.interfaces.ECPublicKey;
import java.util.Arrays;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

class SslCertTest {
    private static final Logger logger = LogManager.getLogger(SslCertTest.class);

    private SslCert sslCert;

    public static final String CERTIFICATE = "MIID/TCCA6OgAwIBAgIIGM2CpiS9WyYwCgYIKoZIzj0EAwIwgYAxNDAyBgNVBAMM\n" +
            "K0FwcGxlIFdvcmxkd2lkZSBEZXZlbG9wZXIgUmVsYXRpb25zIENBIC0gRzIxJjAk\n" +
            "BgNVBAsMHUFwcGxlIENlcnRpZmljYXRpb24gQXV0aG9yaXR5MRMwEQYDVQQKDApB\n" +
            "cHBsZSBJbmMuMQswCQYDVQQGEwJVUzAeFw0xODA2MDEyMjE0MTVaFw0yMDA2MzAy\n" +
            "MjE0MTVaMGwxMjAwBgNVBAMMKWVjYy1jcnlwdG8tc2VydmljZXMtZW5jaXBoZXJt\n" +
            "ZW50X1VDNi1QUk9EMRQwEgYDVQQLDAtpT1MgU3lzdGVtczETMBEGA1UECgwKQXBw\n" +
            "bGUgSW5jLjELMAkGA1UEBhMCVVMwWTATBgcqhkjOPQIBBggqhkjOPQMBBwNCAASz\n" +
            "CVyQGX3syyW2aI6nyfNQe+vjjzjU4rLO0ZiWiVZZSmEzYfACFI8tuDFiDLv9XWrH\n" +
            "EeX0/yNtGVjwAzpanWb/o4ICGDCCAhQwDAYDVR0TAQH/BAIwADAfBgNVHSMEGDAW\n" +
            "gBSEtoTMOoZichZZlOgao71I3zrfCzBHBggrBgEFBQcBAQQ7MDkwNwYIKwYBBQUH\n" +
            "MAGGK2h0dHA6Ly9vY3NwLmFwcGxlLmNvbS9vY3NwMDMtYXBwbGV3d2RyY2EyMDUw\n" +
            "ggEdBgNVHSAEggEUMIIBEDCCAQwGCSqGSIb3Y2QFATCB/jCBwwYIKwYBBQUHAgIw\n" +
            "gbYMgbNSZWxpYW5jZSBvbiB0aGlzIGNlcnRpZmljYXRlIGJ5IGFueSBwYXJ0eSBh\n" +
            "c3N1bWVzIGFjY2VwdGFuY2Ugb2YgdGhlIHRoZW4gYXBwbGljYWJsZSBzdGFuZGFy\n" +
            "ZCB0ZXJtcyBhbmQgY29uZGl0aW9ucyBvZiB1c2UsIGNlcnRpZmljYXRlIHBvbGlj\n" +
            "eSBhbmQgY2VydGlmaWNhdGlvbiBwcmFjdGljZSBzdGF0ZW1lbnRzLjA2BggrBgEF\n" +
            "BQcCARYqaHR0cDovL3d3dy5hcHBsZS5jb20vY2VydGlmaWNhdGVhdXRob3JpdHkv\n" +
            "MDYGA1UdHwQvMC0wK6ApoCeGJWh0dHA6Ly9jcmwuYXBwbGUuY29tL2FwcGxld3dk\n" +
            "cmNhMi5jcmwwHQYDVR0OBBYEFI5aYtQKaJCRpvI1Dgh+Ra4x2iCrMA4GA1UdDwEB\n" +
            "/wQEAwIDKDASBgkqhkiG92NkBicBAf8EAgUAMAoGCCqGSM49BAMCA0gAMEUCIAY/\n" +
            "9gwN/KAAw3EtW3NyeX1UVM3fO+wVt0cbeHL8eM/mAiEAppLm5O/2Ox8uHkxI4U/k\n" +
            "U5vDhJA21DRbzm2rsYN+EcQ=";

    @BeforeEach
    public void init() throws Exception {
        sslCert = new SslCert(Base64.getMimeDecoder().decode(CERTIFICATE));
    }

    @Test
    @DisplayName("Should throw CertPathValidatorException for invalid certificate chain")
    public void testCertificatesValidationShouldThrowException() throws Exception {
        CertificateFactory factory = CertificateFactory.getInstance("X509");
        Certificate leafCert = factory.generateCertificate(
                new FileInputStream("src/test/resources/certs/fake_leaf.der"));
        Certificate rootCert = factory.generateCertificate(
                new FileInputStream("src/main/resources/certs/root_new.der"));
        Certificate middleCert = factory.generateCertificate(
                new FileInputStream("src/main/resources/certs/mid_new.der"));

        assertThrows(CertPathValidatorException.class, () ->
                sslCert.validateCertificate(leafCert, Arrays.asList(middleCert, rootCert)));
    }

    @Test
    @DisplayName("Should return encoded public key from certificate")
    public void shouldReturnPublicKeyEncodedFromCertificate() throws Exception {
        byte[] publicKeyEncoded = sslCert.getPublicKeyEncoded();
        assertNotNull(publicKeyEncoded);
    }

    @Test
    @DisplayName("Should return EC public key from certificate")
    public void shouldReturnECPublicKeyFromCertificate() {
        ECPublicKey ecPublicKey = (ECPublicKey) sslCert.getPublicKey();
        logger.info("PublicKey: " + Util.byteArrayToHexString(ecPublicKey.getEncoded()));
        assertNotNull(ecPublicKey);
    }

    @Test
    @DisplayName("Should calculate correct SHA-1 fingerprint")
    public void shouldCalculateFingerprint() throws Exception {
        String fingerprint = Util.byteArrayToHexString(sslCert.getFingerprint());
        logger.info("Fingerprint: " + fingerprint);
        assertNotNull(fingerprint);
        assertEquals("2dcf50f6924b027e23fd0bbeb40d110df1930feb", fingerprint.toLowerCase());
    }
}
