package com.icici.spring.upgradeatmdebitcard.config;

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
@ConfigurationProperties(prefix = "upgradeatmdebitcard")
public class UpgradeAtmDebitCardProperties {

    private static final Logger log = LoggerFactory.getLogger(UpgradeAtmDebitCardProperties.class);

    private String apiKey;

    private List<String> ipWhitelist;

    @NotBlank(message = "DEH base URL cannot be blank")
    private String dehBaseUrl;

    @NotBlank(message = "DEH upgrade request path cannot be blank")
    private String dehUpgradeRequestPath;

    @NotBlank(message = "Public key for request encryption cannot be blank")
    private String pubKeyRequest;

    @NotBlank(message = "Private key for response decryption cannot be blank")
    private String privKeyResponse;

    @PostConstruct
    public void logConfigSummary() {
        log.info("========================================================================");
        log.info("  UpgradeAtmDebitCardProperties loaded successfully");
        log.info("========================================================================");
        log.info("  DEH Base URL             : {}", dehBaseUrl);
        log.info("  DEH Upgrade Request Path : {}", dehUpgradeRequestPath);
        log.info("  IP Whitelist             : {}", ipWhitelist);
        log.info("  API Key                  : {}", isApiKeyConfigured() ? "ENABLED" : "DISABLED (no key configured)");
        log.info("  Public Key Present       : {}", (pubKeyRequest != null && !pubKeyRequest.trim().isEmpty()) ? "YES" : "NO");
        log.info("  Private Key Present      : {}", (privKeyResponse != null && !privKeyResponse.trim().isEmpty()) ? "YES" : "NO");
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

    public String getDehUpgradeRequestPath() {
        return dehUpgradeRequestPath;
    }

    public void setDehUpgradeRequestPath(String dehUpgradeRequestPath) {
        this.dehUpgradeRequestPath = dehUpgradeRequestPath;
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
