package com.icici.spring.cardlimit.controller;

import com.icici.spring.cardlimit.dto.*;
import com.icici.spring.cardlimit.service.ICardLimitService;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/servicerequest/banks/users")
public class CardLimitController {

    private static final Logger log = LoggerFactory.getLogger(CardLimitController.class);

    private final ICardLimitService service;

    public CardLimitController(ICardLimitService service) {
        this.service = service;
        log.info("CardLimitController initialized with service: {}", service.getClass().getSimpleName());
    }

    @PostMapping(value = "/servicerequests/cardDetails/getLimits",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CardLimitResponse> getLimits(
            @Valid @RequestBody CardLimitRequest request,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[GET LIMITS] Request received, Card ending with: ****{}", maskCardNumber(request.getDebitCardNumber()));
        log.info("[GET LIMITS] UserId: {}, BankId: {}", request.getUserId(), request.getBankId());

        CardLimitResponse response = service.getCardLimits(request, apikey, authorization);

        log.info("[GET LIMITS] Response received successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/servicerequests/cardUpdateDetails/updateLimits",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UpdateCardLimitResponse> updateLimits(
            @Valid @RequestBody UpdateCardLimitRequest request,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[UPDATE LIMITS] Request received, Card ending with: ****{}", maskCardNumber(request.getDebitCardNumber()));
        log.info("[UPDATE LIMITS] UserId: {}, BankId: {}", request.getUserId(), request.getBankId());
        log.info("[UPDATE LIMITS] Limit Change: {}, Type: {}", request.getLimitChange(), request.getTypeOflimit());

        UpdateCardLimitResponse response = service.updateCardLimits(request, apikey, authorization);

        log.info("[UPDATE LIMITS] Response received successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/corpservicerequests/corpcustomdebitcards/upgraderequest",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UpgradeCardResponse> upgradeCard(
            @Valid @RequestBody UpgradeCardRequest request,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[UPGRADE CARD] Request received, UserId: {}, BankId: {}", request.getUserId(), request.getBankId());
        log.info("[UPGRADE CARD] Card Type: {}, Mode: {}", request.getDebitCardType(), request.getMode());

        UpgradeCardResponse response = service.upgradeCard(request, apikey, authorization);

        log.info("[UPGRADE CARD] Response received successfully");
        return ResponseEntity.ok(response);
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "N/A";
        }
        return cardNumber.substring(cardNumber.length() - 4);
    }
}
