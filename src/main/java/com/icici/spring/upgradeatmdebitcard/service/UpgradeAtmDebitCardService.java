package com.icici.spring.upgradeatmdebitcard.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.icici.spring.upgradeatmdebitcard.config.UpgradeAtmDebitCardProperties;
import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardRequest;
import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardResponse;
import com.icici.spring.upgradeatmdebitcard.util.UpgradeAtmDebitCardCryptoUtil;

@Service
public class UpgradeAtmDebitCardService implements IUpgradeAtmDebitCardService {

    private static final Logger log = LoggerFactory.getLogger(UpgradeAtmDebitCardService.class);

    private final UpgradeAtmDebitCardProperties props;
    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public UpgradeAtmDebitCardService(UpgradeAtmDebitCardProperties props,
                                       @Qualifier("upgradeAtmDebitCardRestTemplate") RestTemplate restTemplate) {
        this.props = props;
        this.restTemplate = restTemplate;
        log.info("UpgradeAtmDebitCardService initialized successfully");
        log.info("  DEH Base URL: {}", props.getDehBaseUrl());
    }

    @Override
    public UpgradeAtmDebitCardResponse upgradeAtmDebitCard(UpgradeAtmDebitCardRequest request, String apikey, String authorization) throws Exception {
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Processing upgradeAtmDebitCard request");

        String plainJson = mapper.writeValueAsString(request);
        String dehUrl = props.getDehBaseUrl() + props.getDehUpgradeRequestPath();
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(plainJson, dehUrl, apikey, authorization);

        UpgradeAtmDebitCardResponse response = mapper.readValue(responseJson, UpgradeAtmDebitCardResponse.class);
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] UpgradeAtmDebitCardResponse deserialized successfully");
        return response;
    }

    private String callDeh(String plainJson, String dehUrl, String apikey, String authorization) throws Exception {
        log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl);

        String encryptedBody = UpgradeAtmDebitCardCryptoUtil.encryptPayload(plainJson, props.getPubKeyRequest());
        log.info("[CALL DEH] Encryption completed, size: {} chars", encryptedBody.length());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.set("apikey", apikey);
        headers.set("Authorization", authorization);

        HttpEntity<String> entity = new HttpEntity<>(encryptedBody, headers);

        long startTime = System.currentTimeMillis();
        ResponseEntity<String> dehResponse = restTemplate.postForEntity(dehUrl, entity, String.class);
        long elapsedMs = System.currentTimeMillis() - startTime;

        log.info("[CALL DEH] DEH responded - Status: {}, Time: {} ms", dehResponse.getStatusCode(), elapsedMs);

        String dehBody = dehResponse.getBody();
        if (dehBody == null || dehBody.trim().isEmpty()) {
            log.error("[CALL DEH] EMPTY response received from DEH!");
            throw new RuntimeException("Empty response from DEH");
        }

        String decryptedJson = UpgradeAtmDebitCardCryptoUtil.decryptPayload(dehBody, props.getPrivKeyResponse());
        log.info("[CALL DEH] Decryption completed, size: {} chars", decryptedJson.length());

        return decryptedJson;
    }
}
