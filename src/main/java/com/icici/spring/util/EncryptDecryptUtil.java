package com.icici.spring.util;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

public class EncryptDecryptUtil {

    private Cipher c;
    private static String SALgorithm;
    private static Key encryptDecryptKey;

    public EncryptDecryptUtil(String sMasterKey)
            throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException {

        String sKey = null;
        SALgorithm = "AES";
        sKey = sMasterKey.trim();
        if (sKey.length() != 16) {
            throw new InvalidKeyException("Master key should be of 16 characters");
        }

        byte[] sKeyBytes = sKey.getBytes();
        encryptDecryptKey = new SecretKeySpec(sKeyBytes, SALgorithm);
        System.out.println("encryptKey = " + encryptDecryptKey);
        c = Cipher.getInstance(SALgorithm);
    }

    public String encrypt(String stringToEncrypt)
            throws InvalidKeyException, IllegalStateException,
                   IllegalBlockSizeException, BadPaddingException {

        System.out.println("stringToEncrypt : " + stringToEncrypt);

        c.init(1, encryptDecryptKey);
        byte[] byteCipherText = c.doFinal(stringToEncrypt.getBytes());
        String sEncString = Base64.getEncoder().encodeToString(byteCipherText);
        sEncString = sEncString.replaceAll("\n", "");
        sEncString = sEncString.replaceAll("\r", "");

        return sEncString;
    }

    public String decrypt(String stringToDecrypt)
            throws InvalidKeyException, IOException,
                   IllegalStateException, IllegalBlockSizeException, BadPaddingException {

        System.out.println("stringToDecrypt : " + stringToDecrypt);

        c.init(2, encryptDecryptKey);
        byte[] cipherText = (byte[]) null;
        byte[] clearText = Base64.getDecoder()
                .decode(replaceSpecialChars(stringToDecrypt));
        cipherText = c.doFinal(clearText);

        return bytes2String(cipherText);
    }

    private String bytes2String(byte[] bytes) {

        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bytes.length; i++) {
            stringBuffer.append((char) bytes[i]);
        }

        System.out.println("decrypted key : " + stringBuffer.toString());
        return stringBuffer.toString();
    }

    private String replaceSpecialChars(String str) {

        StringBuffer sb = new StringBuffer();
        String ch = "";
        for (int i = 0; i < str.length(); ++i) {
            if (str.charAt(i) == ' ') {
                sb.append('+');
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
}
