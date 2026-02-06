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

import com.icici.spring.fetchdebitcardlimit.dto.FetchDebitCardLimitRequest;
import com.icici.spring.fetchdebitcardlimit.dto.FetchDebitCardLimitResponse;
import com.icici.spring.fetchdebitcardlimit.service.IFetchDebitCardLimitService;

import javax.validation.Valid;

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
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<FetchDebitCardLimitResponse> getDebitCardLimits(
            @Valid @RequestBody FetchDebitCardLimitRequest request,
            @RequestHeader(value = "apikey", required = false) String apikey,
            @RequestHeader(value = "Authorization") String authorization) throws Exception {

        log.info("[FETCH DEBIT CARD LIMITS] Request received, Card ending with: ****{}", maskCardNumber(request.getDebitCardNumber()));
        log.info("[FETCH DEBIT CARD LIMITS] UserId: {}, BankId: {}", request.getUserId(), request.getBankId());

        FetchDebitCardLimitResponse response = service.getDebitCardLimits(request, apikey, authorization);

        log.info("[FETCH DEBIT CARD LIMITS] Response received successfully");
        return ResponseEntity.ok(response);
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "N/A";
        }
        return cardNumber.substring(cardNumber.length() - 4);
    }
}
