package com.icici.spring.fetchdebitcardlimit.config;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import javax.annotation.PostConstruct;

@Component
@Validated
@ConfigurationProperties(prefix = "fetchdebitcardlimit")
public class FetchDebitCardLimitProperties {

    private static final Logger log = LoggerFactory.getLogger(FetchDebitCardLimitProperties.class);

    private String apiKey;

    private List<String> ipWhitelist;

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
        log.info("  IP Whitelist         : {}", ipWhitelist);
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

    public List<String> getIpWhitelist() {
        return ipWhitelist;
    }

    public void setIpWhitelist(List<String> ipWhitelist) {
        this.ipWhitelist = ipWhitelist;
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
