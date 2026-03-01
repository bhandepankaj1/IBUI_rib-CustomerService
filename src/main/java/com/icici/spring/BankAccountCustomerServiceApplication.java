package com.icici.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

@Configuration
@EnableAutoConfiguration(exclude = { DataSourceAutoConfiguration.class,
		DataSourceTransactionManagerAutoConfiguration.class, HibernateJpaAutoConfiguration.class })
@SpringBootApplication
@EnableFeignClients("com.icici.spring")
@EnableDiscoveryClient
public class BankAccountCustomerServiceApplication {
	public static void main(String[] args) {

//			try {
//				disableCertificateVerification(sslDomain);
//				System.out.println("SSL certificate verification configured for domain: " + sslDomain);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
		SpringApplication.run(BankAccountCustomerServiceApplication.class, args);
	}

//	public static void disableCertificateVerification(String domain) throws Exception {
//		SSLContext sslContext = SSLContext.getInstance("TLS");
//		sslContext.init(null, new TrustManager[] { new X509TrustManager() {
//			public void checkClientTrusted(X509Certificate[] chain, String authType) {
//			}
//
//			public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
//
//				// Check if the server certificate is for the specified domain
//				for (X509Certificate cert : chain) {
//					if (cert.getSubjectX500Principal().getName().contains("CN=" + domain)) {
//						return; // Certificate is valid for the domain
//					}
//				}
//				throw new CertificateException("Invalid certificate for domain: " + domain);
//			}
//
//			public X509Certificate[] getAcceptedIssuers() {
//				return new X509Certificate[0];
//			}
//		} }, new java.security.SecureRandom());
//
//		// Set the custom SSL context as the default SSL context
//		HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
//	}
}
