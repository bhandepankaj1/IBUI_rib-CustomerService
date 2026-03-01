package com.icici.spring.retcustmod.service;

import java.time.LocalDateTime;
import java.util.UUID;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

import com.fasterxml.jackson.databind.ObjectMapper;
import com.icici.spring.retcustmod.config.RetCustModProperties;
import com.icici.spring.retcustmod.dto.RetCustModRequest;
import com.icici.spring.retcustmod.dto.RetCustModResponse;
import com.icici.spring.util.CryptoUtil;

@Service
public class RetCustModService implements IRetCustModService {

    private static final Logger log = LoggerFactory.getLogger(RetCustModService.class);

    @Autowired
    private RetCustModProperties props;

    @Autowired
    @Qualifier("retCustModRestTemplate")
    private RestTemplate restTemplate;

    private final ObjectMapper mapper = new ObjectMapper();

    // ==================== Ret Cust Mod Method ====================

    @Override
    public RetCustModResponse retCustMod(RetCustModRequest request, String apikey, String authorization) throws Exception {
        log.info("[RET CUST MOD SERVICE] Processing request for userId: {}", request.getUserId());

        String plainJson = buildDehRequest(request);
        log.info("[RET CUST MOD SERVICE] DEH request JSON built, size: {} chars", plainJson.length());

        String encryptedRequest = CryptoUtil.encryptPayload(plainJson, props.getPubKeyRequest());
        log.info("[RET CUST MOD SERVICE] Request encrypted successfully");

        String dehUrl = props.getDehBaseUrl() + props.getDehPath();
        log.info("[RET CUST MOD SERVICE] DEH URL: {}", dehUrl);

        String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization);

        RetCustModResponse response = mapper.readValue(decryptedJson, RetCustModResponse.class);
        log.info("[RET CUST MOD SERVICE] Response deserialized successfully");
        return response;
    }

    // ==================== Private Helper Methods ====================

    private String buildDehRequest(RetCustModRequest request) throws Exception {
        String uuid = (request.getRequestUUID() != null && !request.getRequestUUID().trim().isEmpty())
                ? request.getRequestUUID()
                : UUID.randomUUID().toString();
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"));

        // Build PhoneEmailModData array
        List<Map<String, Object>> phoneEmailModData = new ArrayList<>();

        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()) {
            Map<String, Object> emailTypeData = new LinkedHashMap<>();
            emailTypeData.put("CustAttributeId", "UPDATE");
            emailTypeData.put("HiddenCustId", "COMMEML");

            Map<String, Object> emailEntry = new LinkedHashMap<>();
            emailEntry.put("Email", request.getEmail());
            emailEntry.put("PhoneEmailTypeModData", emailTypeData);
            emailEntry.put("PrefFlag", request.getPrefFlag() != null ? request.getPrefFlag() : "Y");
            emailEntry.put("PhoneOrEmail", "EMAIL");
            phoneEmailModData.add(emailEntry);
        }

        if (request.getPhoneNumLocalCode() != null) {
            Map<String, Object> phoneTypeData = new LinkedHashMap<>();
            phoneTypeData.put("CustAttributeId", "UPDATE");
            phoneTypeData.put("HiddenCustId", "CELLPH");

            Map<String, Object> phoneEntry = new LinkedHashMap<>();
            phoneEntry.put("PhoneEmailTypeModData", phoneTypeData);
            phoneEntry.put("PhoneNumCountryCode", request.getPhoneNumCountryCode() != null ? request.getPhoneNumCountryCode() : 91L);
            phoneEntry.put("PhoneNumLocalCode", request.getPhoneNumLocalCode());
            phoneEntry.put("PhoneOrEmail", "PHONE");
            phoneEmailModData.add(phoneEntry);
        }

        // Build Security section
        Map<String, Object> passwordToken = new LinkedHashMap<>();
        passwordToken.put("UserId", new LinkedHashMap<>());
        passwordToken.put("Password", new LinkedHashMap<>());

        Map<String, Object> token = new LinkedHashMap<>();
        token.put("PasswordToken", passwordToken);

        Map<String, Object> security = new LinkedHashMap<>();
        security.put("Token", token);
        security.put("FICertToken", new LinkedHashMap<>());
        security.put("RealUserLoginSessionId", new LinkedHashMap<>());
        security.put("RealUser", new LinkedHashMap<>());
        security.put("RealUserPwd", new LinkedHashMap<>());
        security.put("SSOTransferToken", new LinkedHashMap<>());

        // Build MessageKey
        Map<String, Object> messageKey = new LinkedHashMap<>();
        messageKey.put("RequestUUID", uuid);
        messageKey.put("ServiceRequestId", "RetCustMod");
        messageKey.put("ServiceRequestVersion", 10.2);
        messageKey.put("ChannelId", "TAB");
        messageKey.put("LanguageId", new LinkedHashMap<>());

        // Build RequestMessageInfo
        Map<String, Object> requestMessageInfo = new LinkedHashMap<>();
        requestMessageInfo.put("BankId", "BM3");
        requestMessageInfo.put("TimeZone", new LinkedHashMap<>());
        requestMessageInfo.put("EntityId", new LinkedHashMap<>());
        requestMessageInfo.put("EntityType", new LinkedHashMap<>());
        requestMessageInfo.put("ArmCorrelationId", new LinkedHashMap<>());
        requestMessageInfo.put("MessageDateTime", dateTime);

        // Build RequestHeader
        Map<String, Object> requestHeader = new LinkedHashMap<>();
        requestHeader.put("MessageKey", messageKey);
        requestHeader.put("RequestMessageInfo", requestMessageInfo);
        requestHeader.put("Security", security);

        // Build CustModData
        Map<String, Object> custModData = new LinkedHashMap<>();
        custModData.put("PhoneEmailModData", phoneEmailModData);
        custModData.put("CustId", request.getCustId());

        // Build RetCustModRq
        Map<String, Object> retCustModMainData = new LinkedHashMap<>();
        retCustModMainData.put("CustModData", custModData);

        Map<String, Object> retCustModRq = new LinkedHashMap<>();
        retCustModRq.put("RetCustModMainData", retCustModMainData);

        Map<String, Object> customData = new LinkedHashMap<>();
        customData.put("ModifiedBySystemID", "FIXUSR");

        Map<String, Object> retCustModRequestBody = new LinkedHashMap<>();
        retCustModRequestBody.put("RetCustModRq", retCustModRq);
        retCustModRequestBody.put("RetCustMod_CustomData", customData);

        // Assemble full structure
        Map<String, Object> header = new LinkedHashMap<>();
        header.put("RequestHeader", requestHeader);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("RetCustModRequest", retCustModRequestBody);

        Map<String, Object> fixml = new LinkedHashMap<>();
        fixml.put("Header", header);
        fixml.put("Body", body);

        Map<String, Object> xml = new LinkedHashMap<>();
        xml.put("MessageType", 1200);
        xml.put("ProcCode", "FI_RETCUSTMOD");
        xml.put("FIXML", fixml);

        Map<String, Object> root = new LinkedHashMap<>();
        root.put("XML", xml);

        return mapper.writeValueAsString(root);
    }

    private String callDehEncrypted(String encryptedBody, String dehUrl, String apikey, String auth) throws Exception {
        log.info("[RET CUST MOD SERVICE] Starting DEH communication, URL: {}", dehUrl);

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

        log.info("[RET CUST MOD SERVICE] DEH responded - Status: {}, Time: {} ms", dehResponse.getStatusCode(), elapsedMs);

        String dehBody = dehResponse.getBody();
        if (dehBody == null || dehBody.trim().isEmpty()) {
            log.error("[RET CUST MOD SERVICE] EMPTY response received from DEH!");
            throw new RuntimeException("Empty response from DEH");
        }

        String decryptedJson = CryptoUtil.decryptPayload(dehBody, props.getPrivKeyResponse());
        log.info("[RET CUST MOD SERVICE] Decryption completed, size: {} chars", decryptedJson.length());

        return decryptedJson;
    }
}
