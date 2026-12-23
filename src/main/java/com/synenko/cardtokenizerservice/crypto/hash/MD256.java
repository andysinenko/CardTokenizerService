package com.synenko.cardtokenizerservice.crypto.hash;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class MD256 {
    private static final Logger logger = LoggerFactory.getLogger(MD256.class);

    public static byte[] generateMD256(final byte[] data) {
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA-256");
            md.update(data);
        } catch (NoSuchAlgorithmException e) {
            logger.error(e.getMessage());
        }

        return md.digest();
    }

    public static byte[] generateMD512(final byte[] data) {
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA-384");
            md.update(data);
        } catch (NoSuchAlgorithmException e) {
            logger.error(e.getMessage());
        }

        return md.digest();
    }
}

