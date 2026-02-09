package com.icici.spring.upgradeatmdebitcard.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardResponse;
import com.icici.spring.upgradeatmdebitcard.service.IUpgradeAtmDebitCardService;

@RestController
@RequestMapping("/v2/servicerequest/banks/users")
public class UpgradeAtmDebitCardController {

    private static final Logger log = LoggerFactory.getLogger(UpgradeAtmDebitCardController.class);

    private final IUpgradeAtmDebitCardService service;

    public UpgradeAtmDebitCardController(IUpgradeAtmDebitCardService service) {
        this.service = service;
        log.info("UpgradeAtmDebitCardController initialized with service: {}", service.getClass().getSimpleName());
    }

    @PostMapping(value = "/corpservicerequests/corpcustomdebitcards/upgraderequest",
            consumes = MediaType.TEXT_PLAIN_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UpgradeAtmDebitCardResponse> upgradeAtmDebitCard(
            @RequestBody String encryptedRequest,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[UPGRADE ATM DEBIT CARD] Encrypted request received, size: {} chars", encryptedRequest.length());

        UpgradeAtmDebitCardResponse response = service.upgradeAtmDebitCard(encryptedRequest, apikey, authorization);

        log.info("[UPGRADE ATM DEBIT CARD] Response received successfully");
        return ResponseEntity.ok(response);
    }
}
