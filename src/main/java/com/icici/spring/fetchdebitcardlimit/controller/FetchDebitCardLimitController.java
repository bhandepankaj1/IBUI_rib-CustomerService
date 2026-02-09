package com.icici.spring.fetchdebitcardlimit.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.icici.spring.fetchdebitcardlimit.dto.FetchDebitCardLimitResponse;
import com.icici.spring.fetchdebitcardlimit.service.IFetchDebitCardLimitService;

@RestController
@RequestMapping("/v2/servicerequest/banks/users")
public class FetchDebitCardLimitController {

    private static final Logger log = LoggerFactory.getLogger(FetchDebitCardLimitController.class);

    private final IFetchDebitCardLimitService service;

    public FetchDebitCardLimitController(IFetchDebitCardLimitService service) {
        this.service = service;
        log.info("FetchDebitCardLimitController initialized with service: {}", service.getClass().getSimpleName());
    }

    @PostMapping(value = "/servicerequests/cardDetails/getLimits",
            consumes = MediaType.TEXT_PLAIN_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<FetchDebitCardLimitResponse> getDebitCardLimits(
            @RequestBody String encryptedRequest,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[FETCH DEBIT CARD LIMITS] Encrypted request received, size: {} chars", encryptedRequest.length());

        FetchDebitCardLimitResponse response = service.getDebitCardLimits(encryptedRequest, apikey, authorization);

        log.info("[FETCH DEBIT CARD LIMITS] Response received successfully");
        return ResponseEntity.ok(response);
    }
}
