package com.icici.spring.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;

@Component
public class GIBRedirectionEncryption {

    public static final Logger LOGGER = LoggerFactory.getLogger(DematEncryption.class);

    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    @Autowired
    private Gson gson = new Gson();

    public String encryptString(String requestString, String gibKey)
            throws IllegalBlockSizeException, BadPaddingException, InvalidKeyException,
            InvalidAlgorithmParameterException, NoSuchAlgorithmException,
            NoSuchPaddingException, UnsupportedEncodingException {

        String encryptedString;
        LOGGER.info("request string : " + requestString);
        SecretKeySpec keySpec = new SecretKeySpec(gibKey.getBytes("UTF-8"), "AES");
        byte[] iv = new byte[16];
        SecureRandom sr = new SecureRandom();
        sr.nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

        byte[] cipherBytes = cipher.doFinal(requestString.getBytes(StandardCharsets.UTF_8));

        byte[] ivAndCipher = new byte[iv.length + cipherBytes.length];

        System.arraycopy(iv, 0, ivAndCipher, 0, iv.length);
        System.arraycopy(cipherBytes, 0, ivAndCipher, iv.length, cipherBytes.length);

        encryptedString = Base64.getEncoder().encodeToString(ivAndCipher);

        LOGGER.info("final Encrypted String : " + encryptedString);

        return encryptedString;
    }
}