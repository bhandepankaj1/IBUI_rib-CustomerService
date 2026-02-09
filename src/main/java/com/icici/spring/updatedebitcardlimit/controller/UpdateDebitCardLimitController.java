package com.icici.spring.updatedebitcardlimit.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.icici.spring.updatedebitcardlimit.dto.UpdateDebitCardLimitResponse;
import com.icici.spring.updatedebitcardlimit.service.IUpdateDebitCardLimitService;

@RestController
@RequestMapping("/v2/servicerequest/banks/users")
public class UpdateDebitCardLimitController {

    private static final Logger log = LoggerFactory.getLogger(UpdateDebitCardLimitController.class);

    private final IUpdateDebitCardLimitService service;

    public UpdateDebitCardLimitController(IUpdateDebitCardLimitService service) {
        this.service = service;
        log.info("UpdateDebitCardLimitController initialized with service: {}", service.getClass().getSimpleName());
    }

    @PostMapping(value = "/servicerequests/cardUpdateDetails/updateLimits",
            consumes = MediaType.TEXT_PLAIN_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UpdateDebitCardLimitResponse> updateDebitCardLimits(
            @RequestBody String encryptedRequest,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[UPDATE DEBIT CARD LIMITS] Encrypted request received, size: {} chars", encryptedRequest.length());

        UpdateDebitCardLimitResponse response = service.updateDebitCardLimits(encryptedRequest, apikey, authorization);

        log.info("[UPDATE DEBIT CARD LIMITS] Response received successfully");
        return ResponseEntity.ok(response);
    }
}
