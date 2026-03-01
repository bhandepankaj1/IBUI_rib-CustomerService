package com.icici.spring.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.icici.spring.config.CardLimitProperties;
import com.icici.spring.config.FetchDebitCardLimitProperties;
import com.icici.spring.config.UpdateDebitCardLimitProperties;
import com.icici.spring.config.UpgradeAtmDebitCardProperties;
import com.icici.spring.model.CardLimitRequest;
import com.icici.spring.model.CardLimitResponse;
import com.icici.spring.model.FetchDebitCardLimitRequest;
import com.icici.spring.model.FetchDebitCardLimitResponse;
import com.icici.spring.model.UpdateCardLimitRequest;
import com.icici.spring.model.UpdateCardLimitResponse;
import com.icici.spring.model.UpdateDebitCardLimitRequest;
import com.icici.spring.model.UpdateDebitCardLimitResponse;
import com.icici.spring.model.UpgradeAtmDebitCardRequest;
import com.icici.spring.model.UpgradeAtmDebitCardResponse;
import com.icici.spring.model.UpgradeCardRequest;
import com.icici.spring.model.UpgradeCardResponse;
import com.icici.spring.util.CryptoUtil;
import java.util.UUID;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class CardLimitService implements ICardLimitService {

    private static final Logger log = LoggerFactory.getLogger(CardLimitService.class);

    @Autowired
    private CardLimitProperties props;

    @Autowired
    private FetchDebitCardLimitProperties fetchProps;

    @Autowired
    private UpdateDebitCardLimitProperties updateProps;

    @Autowired
    private UpgradeAtmDebitCardProperties upgradeProps;

    @Autowired
    @Qualifier("cardLimitRestTemplate")
    private RestTemplate restTemplate;

    @Autowired
    @Qualifier("fetchDebitCardLimitRestTemplate")
    private RestTemplate fetchRestTemplate;

    @Autowired
    @Qualifier("updateDebitCardLimitRestTemplate")
    private RestTemplate updateRestTemplate;

    @Autowired
    @Qualifier("upgradeAtmDebitCardRestTemplate")
    private RestTemplate upgradeRestTemplate;

    private final ObjectMapper mapper = new ObjectMapper();

    // ==================== Card Limit V1 Methods ====================

    @Override
    public CardLimitResponse getCardLimits(CardLimitRequest req, String apikey, String auth) throws Exception {
        log.info("[GET LIMITS SERVICE] Processing getCardLimits request");
        String plainJson = mapper.writeValueAsString(req);
        String dehUrl = props.getDehBaseUrl() + props.getDehGetLimitsPath();
        log.info("[GET LIMITS SERVICE] DEH URL: {}", dehUrl);

        String responseJson = callDeh(plainJson, dehUrl, apikey, auth, props.getPubKeyRequest(), props.getPrivKeyResponse(), restTemplate);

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

        String responseJson = callDeh(plainJson, dehUrl, apikey, auth, props.getPubKeyRequest(), props.getPrivKeyResponse(), restTemplate);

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

        String responseJson = callDeh(plainJson, dehUrl, apikey, auth, props.getPubKeyRequest(), props.getPrivKeyResponse(), restTemplate);

        UpgradeCardResponse response = mapper.readValue(responseJson, UpgradeCardResponse.class);
        log.info("[UPGRADE CARD SERVICE] UpgradeCardResponse deserialized successfully");
        return response;
    }

    // ==================== Fetch Debit Card Limit Method ====================

    @Override
    public FetchDebitCardLimitResponse getDebitCardLimits(FetchDebitCardLimitRequest request, String apikey, String authorization) throws Exception {
        log.info("[FETCH DEBIT CARD LIMITS SERVICE] Processing request for userId: {}", request.getUserId());

        if (request.getRequestUUID() == null || request.getRequestUUID().trim().isEmpty()) {
            request.setRequestUUID(UUID.randomUUID().toString());
        }
        log.info("[FETCH DEBIT CARD LIMITS SERVICE] RequestUUID: {}", request.getRequestUUID());

        String plainJson = mapper.writeValueAsString(request);
        log.info("[FETCH DEBIT CARD LIMITS SERVICE] Plain JSON size: {} chars", plainJson.length());

        String encryptedRequest = CryptoUtil.encryptPayload(plainJson, fetchProps.getPubKeyRequest());
        log.info("[FETCH DEBIT CARD LIMITS SERVICE] Request encrypted successfully");

        String dehUrl = fetchProps.getDehBaseUrl() + fetchProps.getDehGetLimitsPath();
        log.info("[FETCH DEBIT CARD LIMITS SERVICE] DEH URL: {}", dehUrl);

        String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization, fetchProps.getPrivKeyResponse(), fetchRestTemplate);

        FetchDebitCardLimitResponse response = mapper.readValue(decryptedJson, FetchDebitCardLimitResponse.class);
        log.info("[FETCH DEBIT CARD LIMITS SERVICE] Response deserialized successfully");
        return response;
    }

    // ==================== Update Debit Card Limit Method ====================

    @Override
    public UpdateDebitCardLimitResponse updateDebitCardLimits(UpdateDebitCardLimitRequest request, String apikey, String authorization) throws Exception {
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Processing request for userId: {}", request.getUserId());

        if (request.getRequestUUID() == null || request.getRequestUUID().trim().isEmpty()) {
            request.setRequestUUID(UUID.randomUUID().toString());
        }
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] RequestUUID: {}", request.getRequestUUID());

        String plainJson = mapper.writeValueAsString(request);
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Plain JSON size: {} chars", plainJson.length());

        String encryptedRequest = CryptoUtil.encryptPayload(plainJson, updateProps.getPubKeyRequest());
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Request encrypted successfully");

        String dehUrl = updateProps.getDehBaseUrl() + updateProps.getDehUpdateLimitsPath();
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] DEH URL: {}", dehUrl);

        String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization, updateProps.getPrivKeyResponse(), updateRestTemplate);

        UpdateDebitCardLimitResponse response = mapper.readValue(decryptedJson, UpdateDebitCardLimitResponse.class);
        log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Response deserialized successfully");
        return response;
    }

    // ==================== Upgrade ATM Debit Card Method ====================

    @Override
    public UpgradeAtmDebitCardResponse upgradeAtmDebitCard(UpgradeAtmDebitCardRequest request, String apikey, String authorization) throws Exception {
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Processing request for userId: {}", request.getUserId());

        if (request.getRequestUUID() == null || request.getRequestUUID().trim().isEmpty()) {
            request.setRequestUUID(UUID.randomUUID().toString());
        }
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] RequestUUID: {}", request.getRequestUUID());

        String plainJson = mapper.writeValueAsString(request);
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Plain JSON size: {} chars", plainJson.length());

        String encryptedRequest = CryptoUtil.encryptPayload(plainJson, upgradeProps.getPubKeyRequest());
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Request encrypted successfully");

        String dehUrl = upgradeProps.getDehBaseUrl() + upgradeProps.getDehUpgradeRequestPath();
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] DEH URL: {}", dehUrl);

        String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization, upgradeProps.getPrivKeyResponse(), upgradeRestTemplate);

        UpgradeAtmDebitCardResponse response = mapper.readValue(decryptedJson, UpgradeAtmDebitCardResponse.class);
        log.info("[UPGRADE ATM DEBIT CARD SERVICE] Response deserialized successfully");
        return response;
    }

    // ==================== Private Helper Methods ====================

    private String callDeh(String plainJson, String dehUrl, String apikey, String auth,
                           String pubKey, String privKey, RestTemplate rt) throws Exception {
        log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl);

        String encryptedBody = CryptoUtil.encryptPayload(plainJson, pubKey);
        log.info("[CALL DEH] Encryption completed, size: {} chars", encryptedBody.length());

        String decryptedJson = callDehEncrypted(encryptedBody, dehUrl, apikey, auth, privKey, rt);
        return decryptedJson;
    }

    private String callDehEncrypted(String encryptedBody, String dehUrl, String apikey, String auth,
                                     String privKey, RestTemplate rt) throws Exception {
        log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        if (apikey != null && !apikey.trim().isEmpty()) {
            headers.set("apikey", apikey);
        }
        headers.set("Authorization", auth);

        HttpEntity<String> entity = new HttpEntity<>(encryptedBody, headers);

        long startTime = System.currentTimeMillis();
        ResponseEntity<String> dehResponse = rt.postForEntity(dehUrl, entity, String.class);
        long elapsedMs = System.currentTimeMillis() - startTime;

        log.info("[CALL DEH] DEH responded - Status: {}, Time: {} ms", dehResponse.getStatusCode(), elapsedMs);

        String dehBody = dehResponse.getBody();
        if (dehBody == null || dehBody.trim().isEmpty()) {
            log.error("[CALL DEH] EMPTY response received from DEH!");
            throw new RuntimeException("Empty response from DEH");
        }

        String decryptedJson = CryptoUtil.decryptPayload(dehBody, privKey);
        log.info("[CALL DEH] Decryption completed, size: {} chars", decryptedJson.length());

        return decryptedJson;
    }
}
