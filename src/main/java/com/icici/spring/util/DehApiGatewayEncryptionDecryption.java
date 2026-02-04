package com.icici.spring.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.logging.Logger;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;

import com.google.gson.Gson;

import com.icici.spring.exception.AccountNotFoundException;
import com.icici.spring.model.APIGatewayRequestResponseObject;

@Component
public class DehApiGatewayEncryptionDecryption {

	public static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(DehApiGatewayEncryptionDecryption.class);

	@Autowired
	private Gson gson;

	@Value("${icici.request.encryption.publicKey}")
	private String publicKeyRequest;

	@Value("${icici.response.encryption.privateKey}")
	private String privateKeyResponse;

	public String encryptPayload(String request) throws AccountNotFoundException {

		String apiRequestJsonString = null;

		try {
			LOGGER.debug("request before encrypting : " + request);

			byte[] decodedPublicKeyForRequest = Base64.getDecoder().decode(publicKeyRequest);

			X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedPublicKeyForRequest);

			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			PublicKey publicKeyForRequest = keyFactory.generatePublic(keySpec);

			// encrypt randomly generated 16-bit session key with public key
			Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
			cipher.init(1, publicKeyForRequest);

			String sessionKey = generateRandomStringForEncryption();
			String encryptedSessionKey = Base64.getEncoder().encodeToString(cipher.doFinal(sessionKey.getBytes()));

			// generate 16-bit iv
			byte[] iv = new byte[16];
			new SecureRandom().nextBytes(iv);
			IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);

			// encrypt + base64 encode the request which is to be sent to the DEH API
			// gateway
			Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			SecretKey keyAES = KeyGenerator.getInstance("AES").generateKey();

			aesCipher.init(1, keyAES, ivParameterSpec);
			byte[] encryptedData = aesCipher.doFinal(request.getBytes());

			String encryptedPayload = Base64.getEncoder().encodeToString(encryptedData);

			LOGGER.debug("encrypted payload : " + encryptedPayload);

			APIGatewayRequestResponseObject gatewayRequest = new APIGatewayRequestResponseObject(
					"", "BankAccount", encryptedSessionKey, "NONE",
					Base64.getEncoder().encodeToString(iv), encryptedPayload, "", "");

			apiRequestJsonString = gson.toJson(gatewayRequest);

			LOGGER.debug("request after encrypting : " + apiRequestJsonString);
			LOGGER.info("request encrypted successfully");

		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
				| BadPaddingException | InvalidKeySpecException | InvalidAlgorithmParameterException e) {

			LOGGER.error("unable to encrypt payload");
			throw new AccountNotFoundException(e.getMessage());
		}

		return apiRequestJsonString;
	}

	public String decrypt(String response) throws AccountNotFoundException {

		String decryptedData = null;

		try {
			APIGatewayRequestResponseObject gatewayResponse = gson.fromJson(response,
					APIGatewayRequestResponseObject.class);

			byte[] decodedPrivateKeyForResponse = Base64.getDecoder().decode(privateKeyResponse);

			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			PrivateKey privateKey = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(decodedPrivateKeyForResponse));

			// decrypting the encrypted key passed with the private key
			Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
			cipher.init(2, privateKey);

			byte[] key = cipher.doFinal(Base64.getDecoder().decode(gatewayResponse.getEncryptedKey()));

			// extracting iv and encrypted data
			byte[] encryptedData = Base64.getDecoder().decode(gatewayResponse.getEncryptedData());

			byte[] iv = Arrays.copyOfRange(encryptedData, 0, 16);
			encryptedData = Arrays.copyOfRange(encryptedData, 16, encryptedData.length);

			// decryption of the payload
			Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			SecretKey keyAES = new SecretKeySpec(key, "AES");
			IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);

			aesCipher.init(2, keyAES, ivParameterSpec);
			decryptedData = new String(aesCipher.doFinal(encryptedData));

			LOGGER.debug("Decrypted data : " + decryptedData);
			LOGGER.info("Decrypted data successfully");

		} catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException
				| BadPaddingException | InvalidAlgorithmParameterException | InvalidKeySpecException e) {

			LOGGER.error("unable to decrypt response");
			handleExceptionComingFromDEH(e);
		}

		return decryptedData;
	}

	private String generateRandomStringForEncryption() {

		String randomNo = null;
		String alphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "0123456789" + "abcdefghijklmnopqrstuvwxyz";

		StringBuilder sb = new StringBuilder(16);

		for (int i = 0; i < 16; i++) {
			int index = (int) (alphaNumericString.length() * Math.random());
			sb.append(alphaNumericString.charAt(index));
		}
		randomNo = sb.toString();
		return randomNo;
	}

	private void handleExceptionComingFromDEH(Exception e) throws AccountNotFoundException {
		HttpClientErrorException httpClientErrorException = (HttpClientErrorException) e;
		LOGGER.error("error logs : ");
		throw new AccountNotFoundException(httpClientErrorException.getResponseHeaders().getFirst("ChannelContext"));
	}
}
