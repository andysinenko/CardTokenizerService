package com.synenko.cardtokenizerservice.crypto.symmetric;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.synenko.cardtokenizerservice.crypto.Util;

import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;

@Component
public class TripleDes {
    private static final Logger logger = LoggerFactory.getLogger(TripleDes.class);

    private byte[] digestOfPassword;

    public TripleDes(@Value("${hexK1}") final String hexK1, @Value("${hexK2}") final String hexK2, @Value("${hexK3}") final String hexK3, @Value("${wsdEmc}") final String wsdCiphered) {
        byte[] transportKey = generateCombinedKey(hexK1, hexK2, hexK3);
        byte[] wsdClear = decrypt(Util.hexStringToByteArray(wsdCiphered), transportKey);
        this.digestOfPassword = wsdClear;
    }

    private byte[] generateCombinedKey(final String hexK1, final String hexK2, final String hexK3) {
        byte[] cc1 = Util.hexStringToByteArray(trim(hexK1));
        byte[] cc2 = Util.hexStringToByteArray(trim(hexK2));
        byte[] cc3 = Util.hexStringToByteArray(trim(hexK3));
        byte[] result = new byte[cc1.length];

        for (int i = 0; i < cc1.length; i++) {
            byte b1 = cc1[i];
            byte b2 = cc2[i];
            byte b3 = cc3[i];
            result[i] = (byte) (b1 ^ b2 ^ b3);
        }

        return result;
    }

    private byte[] createDataWithPadding(byte[] data) throws Exception {
        byte[] controlFields = {(byte) 0x20, (byte) 0x20};
        byte[] randomizeFields = new byte[4];
        SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
        secureRandom.nextBytes(randomizeFields);

        byte[] dataLength = new byte[2];

        String integer = String.format("%02d", data.length);

        if(data.length > 9 && data.length < 100) {
            dataLength[0] = String.valueOf(data.length).getBytes()[0];
            dataLength[1] = String.valueOf(data.length).getBytes()[1];
        } else if(data.length <= 9 && data.length > 0) {
            dataLength[0] = (byte) 0x0;
            dataLength[1] = (byte) String.valueOf(data.length).getBytes()[0];
        } else {
            logger.error("Length value of field for encryption has be between 1 and 99 characters");
            throw new IllegalArgumentException("Length value of field for encryption has be between 1 and 99 characters");
        }

        int diff = 0;
        byte[] tail = null;
        if (data.length % 8 != 0) {
            int i = 0;
            for (i = data.length; ; i++) {
                if (i % 8 == 0) break;
            }
            diff = i - data.length;
        }
        tail = new byte[diff];
        Arrays.fill(tail, (byte) 0b00100001);

        byte[] result = addAll(controlFields, randomizeFields, dataLength, data, tail);

        return result;
    }

    public byte[] encryptDecrypt(final byte[] data, final int encryptMode) throws Exception {
        byte[] buff = null;
        byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
        for (int j = 0, k = 16; j < 8; ) {
            keyBytes[k++] = keyBytes[j++];
        }
        SecretKey secretKey = new SecretKeySpec(keyBytes, "DESede");
        Cipher cipher = null;
        try {
            byte[] dataForCipher = data;
            if (encryptMode == 1) {
                dataForCipher = createDataWithPadding(data);
            }
            cipher = Cipher.getInstance("DESede/CBC/NoPadding");
            cipher.init(encryptMode, secretKey, new IvParameterSpec(new byte[8]));
            buff = cipher.doFinal(dataForCipher);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException | BadPaddingException | InvalidKeyException | InvalidAlgorithmParameterException e) {
            logger.error("{}", e);
            throw new SecurityException(e);
        }
        return buff;
    }

    public byte[] encrypt(final byte[] data, byte[] key) throws Exception {
        byte[] buff = null;
        byte[] keyBytes = Arrays.copyOf(key, 24);
        for (int j = 0, k = 16; j < 8; ) {
            keyBytes[k++] = keyBytes[j++];
        }
        SecretKey secretKey = new SecretKeySpec(keyBytes, "DESede");

        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance("DESede/ECB/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            buff = cipher.doFinal(data);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException | BadPaddingException | InvalidKeyException e) {
            logger.error("{}", e);
            throw new SecurityException(e);
        }
        return buff;
    }

    public byte[] decrypt(final byte[] data, byte[] key) throws SecurityException {
        byte[] buff = null;
        byte[] keyBytes = Arrays.copyOf(key, 24);
        for (int j = 0, k = 16; j < 8; ) {
            keyBytes[k++] = keyBytes[j++];
        }
        SecretKey secretKey = new SecretKeySpec(keyBytes, "DESede");

        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance("DESede/ECB/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            buff = cipher.doFinal(data);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException | BadPaddingException | InvalidKeyException e) {
            logger.error("{}", e);
            throw new SecurityException(e);
        }
        return buff;
    }

    public void setDigestOfPassword(byte[] digestOfPassword) {
        this.digestOfPassword = digestOfPassword;
    }

    private String trim(final String string) {
        return string == null ? null : string.trim();
    }

    private byte[] addAll(final byte[] array1, final byte[] array2, final byte[] array3, final byte[] array4, final byte[] array5) {
        byte[] result = new byte[array1.length + array2.length + array3.length+ array4.length+ array5.length];
        System.arraycopy(array1, 0, result, 0, array1.length);
        System.arraycopy(array2, 0, result, array1.length, array2.length);
        System.arraycopy(array3, 0, result, array1.length + array2.length, array3.length);
        System.arraycopy(array4, 0, result, array1.length + array2.length + array3.length, array4.length);
        System.arraycopy(array5, 0, result, array1.length + array2.length + array3.length + array4.length, array5.length);

        return result;
    }
}
