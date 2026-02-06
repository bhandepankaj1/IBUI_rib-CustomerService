package com.icici.spring.cardlimit.config;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import javax.annotation.PostConstruct;
import javax.validation.constraints.NotBlank;

@Component
@Validated
@ConfigurationProperties(prefix = "cardlimit")
public class CardLimitProperties {

    private static final Logger log = LoggerFactory.getLogger(CardLimitProperties.class);

    private String apiKey;

    private List<String> ipWhitelist;

    @NotBlank(message = "DEH base URL cannot be blank")
    private String dehBaseUrl;

    @NotBlank(message = "DEH get-limits path cannot be blank")
    private String dehGetLimitsPath;

    @NotBlank(message = "DEH update-limits path cannot be blank")
    private String dehUpdateLimitsPath;

    @NotBlank(message = "DEH upgrade-card path cannot be blank")
    private String dehUpgradeCardPath;

    @NotBlank(message = "Public key for request encryption cannot be blank")
    private String pubKeyRequest;

    @NotBlank(message = "Private key for response decryption cannot be blank")
    private String privKeyResponse;

    @PostConstruct
    public void logConfigSummary() {
        log.info("========================================================================");
        log.info("  CardLimitProperties loaded successfully");
        log.info("========================================================================");
        log.info("  DEH Base URL         : {}", dehBaseUrl);
        log.info("  DEH Get Limits Path  : {}", dehGetLimitsPath);
        log.info("  DEH Update Limits    : {}", dehUpdateLimitsPath);
        log.info("  DEH Upgrade Card     : {}", dehUpgradeCardPath);
        log.info("  IP Whitelist         : {}", ipWhitelist);
        log.info("  API Key              : {}", isApiKeyConfigured() ? "ENABLED" : "DISABLED (no key configured)");
        log.info("  Public Key Present   : {}", (pubKeyRequest != null && !pubKeyRequest.trim().isEmpty()) ? "YES" : "NO");
        log.info("  Private Key Present  : {}", (privKeyResponse != null && !privKeyResponse.trim().isEmpty()) ? "YES" : "NO");
        log.info("========================================================================");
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

    public String getDehUpdateLimitsPath() {
        return dehUpdateLimitsPath;
    }

    public void setDehUpdateLimitsPath(String dehUpdateLimitsPath) {
        this.dehUpdateLimitsPath = dehUpdateLimitsPath;
    }

    public String getDehUpgradeCardPath() {
        return dehUpgradeCardPath;
    }

    public void setDehUpgradeCardPath(String dehUpgradeCardPath) {
        this.dehUpgradeCardPath = dehUpgradeCardPath;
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
