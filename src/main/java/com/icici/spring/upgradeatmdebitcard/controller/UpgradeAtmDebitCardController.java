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

import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardRequest;
import com.icici.spring.upgradeatmdebitcard.dto.UpgradeAtmDebitCardResponse;
import com.icici.spring.upgradeatmdebitcard.service.IUpgradeAtmDebitCardService;

import javax.validation.Valid;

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
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UpgradeAtmDebitCardResponse> upgradeAtmDebitCard(
            @Valid @RequestBody UpgradeAtmDebitCardRequest request,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[UPGRADE ATM DEBIT CARD] Request received, Card ending with: ****{}", maskCardNumber(request.getDebitCardNumber()));
        log.info("[UPGRADE ATM DEBIT CARD] UserId: {}, BankId: {}", request.getUserId(), request.getBankId());
        log.info("[UPGRADE ATM DEBIT CARD] DebitCardType: {}, Mode: {}", request.getDebitCardType(), request.getMode());
        log.info("[UPGRADE ATM DEBIT CARD] TypeOfAddress: {}", request.getTypeOfAddress());

        UpgradeAtmDebitCardResponse response = service.upgradeAtmDebitCard(request, apikey, authorization);

        log.info("[UPGRADE ATM DEBIT CARD] Response received successfully, RequestRefNo: {}", response.getRequestRefNo());
        return ResponseEntity.ok(response);
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "N/A";
        }
        return cardNumber.substring(cardNumber.length() - 4);
    }
}
