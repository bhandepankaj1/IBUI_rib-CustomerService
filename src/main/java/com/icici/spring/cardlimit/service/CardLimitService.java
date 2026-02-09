package com.icici.spring.cardlimit.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.icici.spring.cardlimit.config.CardLimitProperties;
import com.icici.spring.cardlimit.dto.CardLimitRequest;
import com.icici.spring.cardlimit.dto.CardLimitResponse;
import com.icici.spring.cardlimit.dto.UpdateCardLimitRequest;
import com.icici.spring.cardlimit.dto.UpdateCardLimitResponse;
import com.icici.spring.cardlimit.dto.UpgradeCardRequest;
import com.icici.spring.cardlimit.dto.UpgradeCardResponse;
import com.icici.spring.cardlimit.util.CryptoUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class CardLimitService implements ICardLimitService {

    private static final Logger log = LoggerFactory.getLogger(CardLimitService.class);

    private final CardLimitProperties props;
    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public CardLimitService(CardLimitProperties props,
                            @Qualifier("cardLimitRestTemplate") RestTemplate restTemplate) {
        this.props = props;
        this.restTemplate = restTemplate;
        log.info("CardLimitService initialized successfully");
        log.info("  DEH Base URL: {}", props.getDehBaseUrl());
    }

    @Override
    public CardLimitResponse getCardLimits(CardLimitRequest req, String apikey, String auth) throws Exception {
        log.info("[GET LIMITS SERVICE] Processing getCardLimits request");
        String plainJson = mapper.writeValueAsString(req);
        String dehUrl = props.getDehBaseUrl() + props.getDehGetLimitsPath();
        log.info("[GET LIMITS SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(plainJson, dehUrl, apikey, auth);

        CardLimitResponse response = mapper.readValue(responseJson, CardLimitResponse.class);
        log.info("[GET LIMITS SERVICE] CardLimitResponse deserialized successfully");
        return response;
    }

    @Override
    public UpdateCardLimitResponse updateCardLimits(UpdateCardLimitRequest req, String apikey, String auth) throws Exception {
        log.info("[UPDATE LIMITS SERVICE] Processing updateCardLimits request");
        String plainJson = mapper.writeValueAsString(req);
        String dehUrl = props.getDehBaseUrl() + props.getDehUpdateLimitsPath();
        log.info("[UPDATE LIMITS SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(plainJson, dehUrl, apikey, auth);

        UpdateCardLimitResponse response = mapper.readValue(responseJson, UpdateCardLimitResponse.class);
        log.info("[UPDATE LIMITS SERVICE] UpdateCardLimitResponse deserialized successfully");
        return response;
    }

    @Override
    public UpgradeCardResponse upgradeCard(UpgradeCardRequest req, String apikey, String auth) throws Exception {
        log.info("[UPGRADE CARD SERVICE] Processing upgradeCard request");
        String plainJson = mapper.writeValueAsString(req);
        String dehUrl = props.getDehBaseUrl() + props.getDehUpgradeCardPath();
        log.info("[UPGRADE CARD SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(plainJson, dehUrl, apikey, auth);

        UpgradeCardResponse response = mapper.readValue(responseJson, UpgradeCardResponse.class);
        log.info("[UPGRADE CARD SERVICE] UpgradeCardResponse deserialized successfully");
        return response;
    }

    private String callDeh(String plainJson, String dehUrl, String apikey, String auth) throws Exception {
        log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl);

        String encryptedBody = CryptoUtil.encryptPayload(plainJson, props.getPubKeyRequest());
        log.info("[CALL DEH] Encryption completed, size: {} chars", encryptedBody.length());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        if (apikey != null && !apikey.trim().isEmpty()) {
            headers.set("apikey", apikey);
        }
        headers.set("Authorization", auth);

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

        String decryptedJson = CryptoUtil.decryptPayload(dehBody, props.getPrivKeyResponse());
        log.info("[CALL DEH] Decryption completed, size: {} chars", decryptedJson.length());

        return decryptedJson;
    }
}
