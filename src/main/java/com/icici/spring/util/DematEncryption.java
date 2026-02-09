package com.icici.spring.util;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;
import com.icici.spring.model.EncryptedResponseObject;

@Component
public class DematEncryption {

    public static final Logger LOGGER = LoggerFactory.getLogger(DematEncryption.class);

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    @Autowired
    private Gson gson = new Gson();

    // @Value("${icici.demat.publicKey}")
    // private String pubkey;

    private String pubkey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAgamrTEPgJpeusOLWJ3mZuB96/XqyYhab7IOjtKazhgP1g...";

    public String encryptDematData(String requestData)
            throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException,
            InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException,
            InvalidKeySpecException, UnsupportedEncodingException {

        String responseJsonString = null;

        LOGGER.info("request string before encrypting : " + requestData);
        LOGGER.info("pubkey " + pubkey);

        byte[] decodedPublicKeyForRequest = Base64.getDecoder().decode(pubkey);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedPublicKeyForRequest);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKeyForRequest = keyFactory.generatePublic(keySpec);

        // encrypt randomly generated 16-bit session key with public key
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyForRequest);

        String key = generateRandomStringForEncryption();
        LOGGER.info("generateRandomString " + key);

        String encryptedSessioKey = Base64.getEncoder().encodeToString(cipher.doFinal(key.getBytes()));
        LOGGER.info("encryptedSessioKey : " + encryptedSessioKey);

        // AES encryption requires a key of 16 bytes (128 bits)
        IvParameterSpec ivParameterSpec = new IvParameterSpec(key.getBytes("UTF-8"));

        // Cipher instance for AES encryption in CBC mode with PKCS5 padding.
        Cipher aesCipher = Cipher.getInstance(ALGORITHM);
        Key keyAES = (Key) new SecretKeySpec(key.getBytes(), "AES");
        aesCipher.init(1, keyAES, ivParameterSpec);

        byte[] encryptedData = aesCipher.doFinal(requestData.getBytes("UTF-8"));
        String encryptedPayLoad = Base64.getEncoder().encodeToString(encryptedData);
        LOGGER.debug("encrypted payload " + encryptedPayLoad);

        EncryptedResponseObject encryptedResponse = new EncryptedResponseObject(encryptedSessioKey, encryptedPayLoad);

        LOGGER.debug("encryptedResponse " + gson.toJson(encryptedResponse));
        responseJsonString = gson.toJson(encryptedResponse);

        return responseJsonString;
    }

    private static String generateRandomStringForEncryption() {

        final SecureRandom ranGen = new SecureRandom();

        String randomNo = null;
        String AlphaNumericString =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0123456789" + "abcdefghijklmnopqrstuvwxyz";

        StringBuilder sb = new StringBuilder(16);

        for (int i = 0; i < 16; i++) {
            Double indexNew = (AlphaNumericString.length() * ranGen.nextDouble());
            int index = indexNew.intValue();
            sb.append(AlphaNumericString.charAt(index));
        }

        randomNo = sb.toString();
        return randomNo;
    }
}
