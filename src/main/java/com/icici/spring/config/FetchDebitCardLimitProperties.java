package com.icici.spring.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
@ConfigurationProperties(prefix = "fetchdebitcardlimit")
public class FetchDebitCardLimitProperties {

    private static final Logger log = LoggerFactory.getLogger(FetchDebitCardLimitProperties.class);

    private String apiKey;

    private String dehBaseUrl;

    private String dehGetLimitsPath;

    private String pubKeyRequest;

    private String privKeyResponse;

    @PostConstruct
    public void logConfigSummary() {
        log.info("========================================================================");
        log.info("  FetchDebitCardLimitProperties loaded successfully");
        log.info("========================================================================");
        log.info("  DEH Base URL         : {}", dehBaseUrl);
        log.info("  DEH Get Limits Path  : {}", dehGetLimitsPath);
        log.info("  API Key              : {}", isApiKeyConfigured() ? "ENABLED" : "DISABLED (no key configured)");
        log.info("  Public Key Present   : {}", (pubKeyRequest != null && !pubKeyRequest.trim().isEmpty()) ? "YES" : "NO");
        log.info("  Private Key Present  : {}", (privKeyResponse != null && !privKeyResponse.trim().isEmpty()) ? "YES" : "NO");
        log.info("========================================================================");
    }

    public boolean isDehConfigured() {
        return dehBaseUrl != null && !dehBaseUrl.trim().isEmpty();
    }

    public boolean isApiKeyConfigured() {
        return apiKey != null && !apiKey.trim().isEmpty();
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getDehBaseUrl() {
        return dehBaseUrl;
    }

    public void setDehBaseUrl(String dehBaseUrl) {
        this.dehBaseUrl = dehBaseUrl;
    }

    public String getDehGetLimitsPath() {
        return dehGetLimitsPath;
    }

    public void setDehGetLimitsPath(String dehGetLimitsPath) {
        this.dehGetLimitsPath = dehGetLimitsPath;
    }

    public String getPubKeyRequest() {
        return pubKeyRequest;
    }

    public void setPubKeyRequest(String pubKeyRequest) {
        this.pubKeyRequest = pubKeyRequest;
    }

    public String getPrivKeyResponse() {
        return privKeyResponse;
    }

    public void setPrivKeyResponse(String privKeyResponse) {
        this.privKeyResponse = privKeyResponse;
    }
}
