package com.synenko.cardtokenizerservice;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import com.synenko.cardtokenizerservice.crypto.Util;
import com.synenko.cardtokenizerservice.crypto.symmetric.Aes;
import com.synenko.cardtokenizerservice.crypto.symmetric.TripleDes;

import javax.crypto.Cipher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TripleDesAndAesTests {
    private static final Logger logger = LogManager.getLogger(TripleDesAndAesTests.class);

    private final TripleDes tripleDES = new TripleDes(
            "E38FD6D9EF85A892F2FBFDD083A407AE",
            "D0085DBFFB3723B926CB7980B9EA6268",
            "20295EBC0B80BF5EF7F78C9125686D3B",
            "B72C29458B93573056EECCF78EE3B212"
    );

    @Test
    public void tripleDesShouldEncryptAndDecryptData() throws Exception {
        final String plainText = "Text for test encrypting";

        byte[] encrypted = tripleDES.encryptDecrypt(plainText.getBytes("UTF-8"), Cipher.ENCRYPT_MODE);
        byte[] decrypted = tripleDES.encryptDecrypt(encrypted, Cipher.DECRYPT_MODE);
        String decryptedText = new String(decrypted);

        logger.info("before encrypting: " + plainText);
        logger.info("after decrypting: " + decryptedText);

        assertTrue(decryptedText.contains(plainText));
    }

    @Test
    public void shouldEncryptAndDecryptTestMessageByAESGCM() throws Exception {
        String appleAesKey = "083080D3D0C521C02CD3AE2134363D09EA50DFF914677FAB9E22F18F9C28A3B9";
        String plainText = "{\"Parameter1\":\"Value1\",\"Parameter2\":\"Value2\",\"Parameter3\":\"Value3\"}";
        // Ожидаемый ciphertext по Apple Pay spec (нулевой IV, одноразовый ключ)
        String expectedCipherText = "E3EF6BA2FFA05B6985FE129E3CB6845C4EA1E94AE98D31A538A4E24906FB720D764D640894CD9DE7CEC00114396651A1CCAEDCF480C57A959E925C04492B9CF85FC711FAB3CBED10DC2BA99A2BB063CEFF8DE1";

        Aes aes = new Aes(Util.hexStringToByteArray(appleAesKey));
        try {
            byte[] cipherText = aes.encrypt(plainText.getBytes("UTF-8"));
            byte[] decryptedBytes = aes.decrypt(cipherText);
            String decryptedText = new String(decryptedBytes);

            logger.info("plainText:     " + plainText);
            logger.info("cipherText:    " + Util.byteArrayToHexString(cipherText));
            logger.info("decryptedText: " + decryptedText);

            assertEquals(expectedCipherText, Util.byteArrayToHexString(cipherText));
            assertEquals(plainText, decryptedText);
        } finally {
            aes.clear();
        }
    }
}