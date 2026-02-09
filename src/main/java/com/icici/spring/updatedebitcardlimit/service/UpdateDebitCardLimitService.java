package com.icici.spring.updatedebitcardlimit.service;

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
import com.icici.spring.updatedebitcardlimit.config.UpdateDebitCardLimitProperties;
import com.icici.spring.updatedebitcardlimit.dto.UpdateDebitCardLimitRequest;
import com.icici.spring.updatedebitcardlimit.dto.UpdateDebitCardLimitResponse;
import com.icici.spring.updatedebitcardlimit.util.UpdateDebitCardLimitCryptoUtil;

@Service
public class UpdateDebitCardLimitService implements IUpdateDebitCardLimitService {

    private static final Logger log = LoggerFactory.getLogger(UpdateDebitCardLimitService.class);

    private final UpdateDebitCardLimitProperties props;
    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    public UpdateDebitCardLimitService(UpdateDebitCardLimitProperties props,
                                        @Qualifier("updateDebitCardLimitRestTemplate") RestTemplate restTemplate) {
        this.props = props;
        this.restTemplate = restTemplate;
        log.info("UpdateDebitCardLimitService initialized successfully");
        log.info("  DEH Base URL: {}", props.getDehBaseUrl());
    }

    @Override
    public UpdateDebitCardLimitResponse updateDebitCardLimits(String encryptedRequest, String apikey, String authorization) throws Exception {
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Processing encrypted request");

        // Step 1: Decrypt the incoming request from UI
        String plainJson = UpdateDebitCardLimitCryptoUtil.decryptPayload(encryptedRequest, props.getPrivKeyResponse());
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Request decrypted successfully");

        // Step 2: Deserialize to request POJO
        UpdateDebitCardLimitRequest request = mapper.readValue(plainJson, UpdateDebitCardLimitRequest.class);
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Request deserialized - UserId: {}, BankId: {}", request.getUserId(), request.getBankId());

        // Step 3: Validate required fields
        validateRequest(request);

        // Step 4: Continue with existing flow - serialize back to JSON for DEH encryption
        String requestJson = mapper.writeValueAsString(request);
        String dehUrl = props.getDehBaseUrl() + props.getDehUpdateLimitsPath();
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(requestJson, dehUrl, apikey, authorization);

        UpdateDebitCardLimitResponse response = mapper.readValue(responseJson, UpdateDebitCardLimitResponse.class);
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] UpdateDebitCardLimitResponse deserialized successfully");
        return response;
    }

    private void validateRequest(UpdateDebitCardLimitRequest request) {
        StringBuilder errors = new StringBuilder();
        if (isBlank(request.getUserId())) errors.append("userId is mandatory; ");
        if (isBlank(request.getBankId())) errors.append("bankId is mandatory; ");
        if (isBlank(request.getAccountNumber())) errors.append("accountNumber is mandatory; ");
        if (isBlank(request.getDebitCardNumber())) errors.append("debitCardNumber is mandatory; ");
        if (isBlank(request.getLimitChange())) errors.append("limitChange is mandatory; ");
        if (isBlank(request.getTypeOflimit())) errors.append("typeOflimit is mandatory; ");
        if (errors.length() > 0) {
            throw new IllegalArgumentException("Validation failed: " + errors.toString().trim());
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String callDeh(String plainJson, String dehUrl, String apikey, String authorization) throws Exception {
        log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl);

        String encryptedBody = UpdateDebitCardLimitCryptoUtil.encryptPayload(plainJson, props.getPubKeyRequest());
        log.info("[CALL DEH] Encryption completed, size: {} chars", encryptedBody.length());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        if (apikey != null && !apikey.trim().isEmpty()) {
            headers.set("apikey", apikey);
        }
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

        String decryptedJson = UpdateDebitCardLimitCryptoUtil.decryptPayload(dehBody, props.getPrivKeyResponse());
        log.info("[CALL DEH] Decryption completed, size: {} chars", decryptedJson.length());

        return decryptedJson;
    }
}
