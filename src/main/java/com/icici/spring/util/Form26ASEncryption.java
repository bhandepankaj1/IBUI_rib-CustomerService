package com.icici.spring.util;

import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.MGF1ParameterSpec;
import java.util.Base64;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Form26ASEncryption {

	public static final Logger LOGGER = LoggerFactory.getLogger(Form26ASEncryption.class);

	public static String signatureCreation(String plaintext) {

		try {

			String base64Certificate = "MIIFNDCCAxmgAwIBAgIQdiQ269smd1qFYM6kqC/hfZANBgkqhkiG9w0BAQsFADAG\n"
					+ "MQswCQYDVQQGEwJJESMBAGA1UECmhJSMUsKawEGUETJMRcWQYDQDEWSDQeEg\n"
					+ "YBNVBATK10MRlWEAVDVQQKEWJlbnRPSBQSkXFZAVBGNVBAMTDKNDQSBmRp\n"
					+ "VSAYMDIYMIICJANBgkqhkiG9w0BAQEFAAOCAg8AMIICCgKCAgEAV3EBuduc8HVQ\n"
					+ "OSWJZCQpJQPGewJ3EdQQhOVG4qQFP78mdR/vuATX183G7nF9RLVmJg8GKr/b\n"
					+ "nX6pD4y57bMjAs8WEZ1eFClZzFCB8iNSrShuCMMCx66VYqT\n"
					+ "aNL6E31438eIUdIMIlkZeYBdKhvfpAVjcwq8wCMdmqx6v561T/Rlxy2zuEh\n";

			X509Certificate cert = parseX509Certificate(base64Certificate);
			PublicKey publicKey = cert.getPublicKey();

			Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
			OAEPParameterSpec oaep256 = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256,
					PSource.PSpecified.DEFAULT);
			cipher.init(Cipher.ENCRYPT_MODE, publicKey, oaep256);
			byte[] encrypted = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
			return Base64.getEncoder().encodeToString(encrypted);
		} catch (Exception e) {
			throw new RuntimeException("RSA-OAEP encryption failed: " + e.getMessage(), e);
		}
	}

	private static X509Certificate parseX509Certificate(String base64PemCert) throws Exception {
		String normalized = base64PemCert.replace("-----BEGIN CERTIFICATE-----", "")
				.replace("-----END CERTIFICATE-----", "").replaceAll("\\s", "");
		byte[] der = Base64.getDecoder().decode(normalized);
		CertificateFactory cf = CertificateFactory.getInstance("X.509");
		return (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(der));
	}
}