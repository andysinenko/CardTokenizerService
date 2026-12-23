package com.synenko.cardtokenizerservice.crypto.asymmetric;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.synenko.cardtokenizerservice.crypto.Util;
import com.synenko.cardtokenizerservice.crypto.hash.MD256;

import javax.crypto.KeyAgreement;
import java.math.BigInteger;
import java.security.*;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;

/**
 * ECDH key agreement для Apple Pay (secp256r1 / NIST SP 800-56A KDF).
 * Создавать через new Ecdh(otherPublicKeyEncoded) на каждый запрос.
 */
public class Ecdh {
    private static final Logger logger = LoggerFactory.getLogger(Ecdh.class);
    private static final String COUNTER = "00000001";
    private static final String ALGORITHM_ID_LENGTH = "0D";
    private static final String ALGORITHM_ID = "69642D6165733235362D47434D";
    private static final String PARTY_U_INFO = "4170706C65";

    private final PublicKey otherPublicKey;
    private byte[] ephemeralPublicKey;

    public Ecdh(byte[] otherPublicKeyEncoded) throws GeneralSecurityException {
        EncodedKeySpec spec = new X509EncodedKeySpec(otherPublicKeyEncoded);
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        this.otherPublicKey = keyFactory.generatePublic(spec);
    }

    private KeyPair generateKeyPair() throws GeneralSecurityException {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("EC");
        kpg.initialize(new ECGenParameterSpec("secp256r1"), null);
        return kpg.generateKeyPair();
    }

    /**
     * Кодируем ephemeral public key в uncompressed point format: 0x04 || X(32) || Y(32).
     * Паддинг до 32 байт обязателен — BigInteger.toString(16) не добавляет leading zeros.
     */
    private byte[] generateEncodedEphemeralPublicKey(ECPublicKey ecPublicKey) {
        ECPoint w = ecPublicKey.getW();
        byte[] xArr = toByteArray32(w.getAffineX());
        byte[] yArr = toByteArray32(w.getAffineY());

        byte[] res = new byte[65]; // 1 + 32 + 32
        res[0] = 0x04;
        System.arraycopy(xArr, 0, res, 1, 32);
        System.arraycopy(yArr, 0, res, 33, 32);

        logger.debug("Ephemeral public key encoded: {}", Util.byteArrayToHexString(res));
        return res;
    }

    private byte[] toByteArray32(BigInteger n) {
        byte[] raw = n.toByteArray();
        if (raw.length == 33 && raw[0] == 0x00) {
            return Arrays.copyOfRange(raw, 1, 33);
        }
        if (raw.length < 32) {
            byte[] padded = new byte[32];
            System.arraycopy(raw, 0, padded, 32 - raw.length, raw.length);
            return padded;
        }
        return raw;
    }

    private byte[] generateSharedSecret() throws Exception {
        KeyPair kp = generateKeyPair();
        this.ephemeralPublicKey = generateEncodedEphemeralPublicKey((ECPublicKey) kp.getPublic());
        PrivateKey privateKey = kp.getPrivate();

        KeyAgreement ka = KeyAgreement.getInstance("ECDH");
        ka.init(privateKey);
        ka.doPhase(otherPublicKey, true);
        byte[] sharedSecret = ka.generateSecret();
        logger.debug("Shared secret = {}", Util.byteArrayToHexString(sharedSecret));
        return sharedSecret;
    }

    private String generateOtherInfoNIST() throws Exception {
        byte[] sharedSecret = generateSharedSecret();
        return (COUNTER
                + Util.byteArrayToHexString(sharedSecret)
                + ALGORITHM_ID_LENGTH
                + ALGORITHM_ID
                + PARTY_U_INFO
                + Util.byteArrayToHexString(ephemeralPublicKey)).toLowerCase();
    }

    public byte[] getSharedSecret() throws Exception {
        String kdf = generateOtherInfoNIST();
        logger.debug("KDF = {}", kdf);
        byte[] digest = MD256.generateMD256(Util.hexStringToByteArray(kdf));
        logger.debug("AES key = {}", Util.byteArrayToHexString(digest).toLowerCase());
        return digest;
    }

    public byte[] getEphemeralPublicKey() {
        return ephemeralPublicKey;
    }
}
