package com.icici.spring.util;

import java.beans.IntrospectionException;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

import org.apache.commons.codec.binary.Base64;

import com.icici.spring.model.BankAccountDetailRequest;
import com.icici.spring.model.BankAccountDetailResponse;

public class IpielContextParser {

    static Cipher cipher;
    static SecretKey myDesKey;

    public IpielContextParser(String secretKey) {
        try {
            DESKeySpec dks = new DESKeySpec(secretKey.getBytes());
            SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
            myDesKey = skf.generateSecret(dks);
            cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String encodeBeanToString(BankAccountDetailRequest student)
            throws IllegalBlockSizeException, BadPaddingException, InvalidKeyException {

        String result = null;
        byte[] text = JSONUtils.toJSON(student).getBytes();
        cipher.init(Cipher.ENCRYPT_MODE, myDesKey);
        byte[] textEncrypted = cipher.doFinal(text);
        result = Base64.encodeBase64String(textEncrypted);

        return result;
    }

    public static String encodeBeanToStringBank(BankAccountDetailResponse student)
            throws IllegalBlockSizeException, BadPaddingException, InvalidKeyException {

        String result = null;
        byte[] text = JSONUtils.toJSON(student).getBytes();
        cipher.init(Cipher.ENCRYPT_MODE, myDesKey);
        byte[] textEncrypted = cipher.doFinal(text);
        result = Base64.encodeBase64String(textEncrypted);

        return result;
    }

    public static BankAccountDetailRequest decodeStringToBean(String param)
            throws IOException, InvalidKeyException, IllegalBlockSizeException,
                   BadPaddingException, IntrospectionException {

        byte[] decodedBytes = Base64.decodeBase64(param);
        cipher.init(Cipher.DECRYPT_MODE, myDesKey);
        byte[] textDecrypted = cipher.doFinal(decodedBytes);

        return JSONUtils.parseJSON(
                new String(textDecrypted),
                BankAccountDetailRequest.class
        );
    }

    public static BankAccountDetailResponse decodeStringToBeanBankResponse(String param)
            throws IOException, InvalidKeyException, IllegalBlockSizeException,
                   BadPaddingException, IntrospectionException {

        byte[] decodedBytes = Base64.decodeBase64(param);
        cipher.init(Cipher.DECRYPT_MODE, myDesKey);
        byte[] textDecrypted = cipher.doFinal(decodedBytes);

        return JSONUtils.parseJSON(
                new String(textDecrypted),
                BankAccountDetailResponse.class
        );
    }
}
