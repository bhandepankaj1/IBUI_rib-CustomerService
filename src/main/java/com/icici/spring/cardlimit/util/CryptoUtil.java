package com.icici.spring.cardlimit.util;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class CryptoUtil {

    private static final Logger log = LoggerFactory.getLogger(CryptoUtil.class);
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
//======================================================================================
    public static PublicKey loadPublicKeyFromBase64(String base64Key) throws Exception {
        log.info("[CRYPTO] Loading RSA public key from Base64 ({} chars)", base64Key.length());
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
        PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(spec);
        log.info("[CRYPTO] RSA public key loaded successfully");
        return publicKey;
    }
//======================================================================================
    public static PrivateKey loadPrivateKeyFromBase64(String base64Key) throws Exception {
        log.info("[CRYPTO] Loading RSA private key from Base64 ({} chars)", base64Key.length());
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        PrivateKey privateKey = KeyFactory.getInstance("RSA").generatePrivate(spec);
        log.info("[CRYPTO] RSA private key loaded successfully");
        return privateKey;
    }
//======================================================================================
    public static String generateRandomSessionKey() {
        StringBuilder sb = new StringBuilder(16);
        for (int i = 0; i < 16; i++) {
            sb.append(ALPHANUMERIC.charAt(RANDOM.nextInt(ALPHANUMERIC.length())));
        }
        return sb.toString();
    }
//======================================================================================
    public static String encryptPayload(String plainJson, String pubKeyBase64) throws Exception {
        log.info("[CRYPTO ENCRYPT] Starting payload encryption, size: {} chars", plainJson.length());
        try {
            PublicKey publicKey = loadPublicKeyFromBase64(pubKeyBase64);

            String sessionKey = generateRandomSessionKey();
            byte[] aesKeyBytes = sessionKey.getBytes("UTF-8");

            byte[] iv = new byte[16];
            RANDOM.nextBytes(iv);

            SecretKeySpec aesSpec = new SecretKeySpec(aesKeyBytes, "AES");
            Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            aesCipher.init(Cipher.ENCRYPT_MODE, aesSpec, new IvParameterSpec(iv));
            byte[] encrypted = aesCipher.doFinal(plainJson.getBytes("UTF-8"));

            Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            rsaCipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] encryptedKey = rsaCipher.doFinal(aesKeyBytes);

            ObjectNode node = mapper.createObjectNode();
            node.put("encryptedKey", Base64.getEncoder().encodeToString(encryptedKey));
            node.put("iv", Base64.getEncoder().encodeToString(iv));
            node.put("encryptedData", Base64.getEncoder().encodeToString(encrypted));

            String result = mapper.writeValueAsString(node);
            log.info("[CRYPTO ENCRYPT] Payload encryption completed, size: {} chars", result.length());
            return result;

        } catch (Exception e) {
            log.error("[CRYPTO ENCRYPT] ENCRYPTION FAILED: {}", e.getMessage(), e);
            throw e;
        }
    }
//======================================================================================
    public static String decryptPayload(String responseJson, String privKeyBase64) throws Exception {
        log.info("[CRYPTO DECRYPT] Starting payload decryption, size: {} chars", responseJson.length());
        try {
            PrivateKey privateKey = loadPrivateKeyFromBase64(privKeyBase64);

            ObjectNode node = (ObjectNode) mapper.readTree(responseJson);
            String encryptedKeyB64 = node.get("encryptedKey").asText();
            String encryptedDataB64 = node.get("encryptedData").asText();

            Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            rsaCipher.init(Cipher.DECRYPT_MODE, privateKey);
            byte[] aesKeyBytes = rsaCipher.doFinal(Base64.getDecoder().decode(encryptedKeyB64));

            byte[] combined = Base64.getDecoder().decode(encryptedDataB64);
            byte[] iv = Arrays.copyOfRange(combined, 0, 16);
            byte[] ciphertext = Arrays.copyOfRange(combined, 16, combined.length);

            SecretKeySpec aesSpec = new SecretKeySpec(aesKeyBytes, "AES");
            Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            aesCipher.init(Cipher.DECRYPT_MODE, aesSpec, new IvParameterSpec(iv));
            byte[] plainBytes = aesCipher.doFinal(ciphertext);

            String result = new String(plainBytes, "UTF-8");
            log.info("[CRYPTO DECRYPT] Payload decryption completed, size: {} chars", result.length());
            return result;

        } catch (Exception e) {
            log.error("[CRYPTO DECRYPT] DECRYPTION FAILED: {}", e.getMessage(), e);
            throw e;
        }
    }
//======================================================================================
}
