package com.synenko.cardtokenizerservice.crypto.symmetric;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Arrays;

/**
 * AES-256-GCM шифрование для Apple Pay.
 * IV фиксирован нулями согласно Apple Pay Payment Token specification —
 * безопасно т.к. ключ одноразовый (ephemeral ECDH).
 *
 * Создавать через new Aes(key), использовать один раз, вызвать clear().
 */
public class Aes {
    private static final Logger logger = LoggerFactory.getLogger(Aes.class);

    private static final int GCM_IV_LENGTH = 12;
    private static final int GCM_TAG_LENGTH_BITS = 128;
    private static final byte[] APPLE_PAY_IV = new byte[GCM_IV_LENGTH];

    private final byte[] aesSecretKeyEncoded;

    public Aes(byte[] aesSecretKeyEncoded) {
        this.aesSecretKeyEncoded = aesSecretKeyEncoded.clone();
    }

    public byte[] encrypt(final byte[] data) throws Exception {
        return buildCipher(Cipher.ENCRYPT_MODE).doFinal(data);
    }

    public byte[] decrypt(final byte[] data) throws Exception {
        return buildCipher(Cipher.DECRYPT_MODE).doFinal(data);
    }

    private Cipher buildCipher(int mode) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(aesSecretKeyEncoded, "AES");
        GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, APPLE_PAY_IV);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(mode, keySpec, gcmSpec);
        return cipher;
    }

    public void clear() {
        Arrays.fill(aesSecretKeyEncoded, (byte) 0);
    }
}
