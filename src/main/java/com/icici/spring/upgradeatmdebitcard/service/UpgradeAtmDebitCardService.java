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
    public UpgradeAtmDebitCardResponse upgradeAtmDebitCard(String encryptedRequest, String apikey, String authorization) throws Exception {
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Processing encrypted request");

        // Step 1: Decrypt the incoming request from UI
        String plainJson = UpgradeAtmDebitCardCryptoUtil.decryptPayload(encryptedRequest, props.getPrivKeyResponse());
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Request decrypted successfully");

        // Step 2: Deserialize to request POJO
        UpgradeAtmDebitCardRequest request = mapper.readValue(plainJson, UpgradeAtmDebitCardRequest.class);
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Request deserialized - UserId: {}, BankId: {}", request.getUserId(), request.getBankId());

        // Step 3: Validate required fields
        validateRequest(request);

        // Step 4: Continue with existing flow - serialize back to JSON for DEH encryption
        String requestJson = mapper.writeValueAsString(request);
        String dehUrl = props.getDehBaseUrl() + props.getDehUpgradeRequestPath();
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(requestJson, dehUrl, apikey, authorization);

        UpgradeAtmDebitCardResponse response = mapper.readValue(responseJson, UpgradeAtmDebitCardResponse.class);
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] UpgradeAtmDebitCardResponse deserialized successfully");
        return response;
    }

    private void validateRequest(UpgradeAtmDebitCardRequest request) {
        StringBuilder errors = new StringBuilder();
        if (isBlank(request.getUserId())) errors.append("userId is mandatory; ");
        if (isBlank(request.getBankId())) errors.append("bankId is mandatory; ");
        if (isBlank(request.getSavingsAccNumber())) errors.append("savingsAccNumber is mandatory; ");
        if (isBlank(request.getDebitCardNumber())) errors.append("debitCardNumber is mandatory; ");
        if (isBlank(request.getDebitCardType())) errors.append("debitCardType is mandatory; ");
        if (isBlank(request.getMobileNumber())) errors.append("mobileNumber is mandatory; ");
        if (isBlank(request.getEmailId())) errors.append("emailId is mandatory; ");
        if (isBlank(request.getPanCardDetails())) errors.append("panCardDetails is mandatory; ");
        if (isBlank(request.getCardTypeRadio())) errors.append("CardTypeRadio is mandatory; ");
        if (isBlank(request.getNameOnCard())) errors.append("nameOnCard is mandatory; ");
        if (isBlank(request.getExpDebitCardType())) errors.append("expDebitCardType is mandatory; ");
        if (isBlank(request.getMinorAct())) errors.append("minorAct is mandatory; ");
        if (isBlank(request.getEdcType())) errors.append("edcType is mandatory; ");
        if (isBlank(request.getMode())) errors.append("mode is mandatory; ");
        if (errors.length() > 0) {
            throw new IllegalArgumentException("Validation failed: " + errors.toString().trim());
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String callDeh(String plainJson, String dehUrl, String apikey, String authorization) throws Exception {
        log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl);

        String encryptedBody = UpgradeAtmDebitCardCryptoUtil.encryptPayload(plainJson, props.getPubKeyRequest());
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

        String decryptedJson = UpgradeAtmDebitCardCryptoUtil.decryptPayload(dehBody, props.getPrivKeyResponse());
        log.info("[CALL DEH] Decryption completed, size: {} chars", decryptedJson.length());

        return decryptedJson;
    }
}
