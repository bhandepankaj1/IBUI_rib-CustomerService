package com.icici.spring.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.icici.spring.model.*;

import jakarta.validation.Valid;

/**
 * LOCAL-ONLY test controller (active only when spring.profiles.active=local).
 *
 * No session cookie, no Redis, no DEH encryption required.
 * Use these endpoints for Postman testing in local environment.
 *
 * Base URL: http://localhost:8081/test/bankaccounts
 */
@Profile("local")
@RestController
@RequestMapping("/test/bankaccounts")
public class LocalTestController {

    private static final Logger LOGGER = LoggerFactory.getLogger(LocalTestController.class);

    // ==================== 1. Fetch Debit Card Limits ====================
    //
    // POST http://localhost:8081/test/bankaccounts/fetchDebitCardLimits
    // Content-Type: application/json
    //
    // Request body:
    // {
    //   "userId": "SRIRET",
    //   "bankId": "DBS",
    //   "accountNumber": "123456789",
    //   "debitCardNumber": "4018066262025300"
    // }

    @PostMapping(
        value = "/fetchDebitCardLimits",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<FetchDebitCardLimitResponse> fetchDebitCardLimits(
            @RequestBody @Valid FetchDebitCardLimitRequest request) {

        LOGGER.info("[TEST] fetchDebitCardLimits called for userId: {}, accountNumber: {}",
                request.getUserId(), request.getAccountNumber());

        FetchDebitCardLimitResponse response = new FetchDebitCardLimitResponse();
        response.setAccountNumber(request.getAccountNumber());
        response.setDebitCardNumber(request.getDebitCardNumber());
        response.setEmailID("xxxxx@infy.com");
        response.setMobileNumber("xxxxxxxx9898");
        response.setCardType("EMV SALARY GOLD");

        // Domestic Limits
        response.setAtmLimit("75000");
        response.setPosLimit("500000");
        response.setEcomLimit("500000");
        response.setContDomLimit("0");

        // International Limits
        response.setAtmIntLimit("150000");
        response.setPosIntLimit("200000");
        response.seteComIntLimit("0");
        response.setContIntLimit("0");

        // Domestic Flags
        response.setAtmDomFlag("Y");
        response.setPosDomFlag("Y");
        response.setEcomDomFlag("Y");
        response.setContDomFlag("Y");

        // International Flags
        response.setAtmIntFlag("Y");
        response.setPosIntFlag("Y");
        response.setEcomIntFlag("Y");
        response.setContIntFlag("Y");

        // International Activation
        response.setActivatedForInternationalLimit("Y");

        LOGGER.info("[TEST] fetchDebitCardLimits returning mock response");
        return ResponseEntity.ok(response);
    }

    // ==================== 2. Update Debit Card Limits ====================
    //
    // POST http://localhost:8081/test/bankaccounts/updateDebitCardLimits
    // Content-Type: application/json
    //
    // Request body:
    // {
    //   "userId": "SRIRET",
    //   "bankId": "DBS",
    //   "accountNumber": "123456789",
    //   "debitCardNumber": "4143676255007137",
    //   "atmDomesticFlag": "Y",
    //   "atmInternationalFlag": "Y",
    //   "posDomesticFlag": "Y",
    //   "posInternationalFlag": "Y",
    //   "ecomDomesticFlag": "Y",
    //   "ecomInternationalFlag": "Y",
    //   "nfcDomesticFlag": "Y",
    //   "nfcInternationalFlag": "Y",
    //   "limitChange": "Temporary",
    //   "activatedForInternationalLimit": "Y",
    //   "typeOflimit": "Both",
    //   "limitForCW": "75000",
    //   "limitForRT": "50000",
    //   "limitForET": "50000",
    //   "limitForCP": "15000",
    //   "ilimitForCW": "20000",
    //   "ilimitForRT": "3000",
    //   "ilimitForET": "50000",
    //   "ilimitForCP": "40000",
    //   "emailID": "shree@infosys.com"
    // }

    @PostMapping(
        value = "/updateDebitCardLimits",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<UpdateDebitCardLimitResponse> updateDebitCardLimits(
            @RequestBody @Valid UpdateDebitCardLimitRequest request) {

        LOGGER.info("[TEST] updateDebitCardLimits called for userId: {}, accountNumber: {}, limitChange: {}, typeOflimit: {}",
                request.getUserId(), request.getAccountNumber(),
                request.getLimitChange(), request.getTypeOflimit());

        UpdateDebitCardLimitResponse response = new UpdateDebitCardLimitResponse();

        // Echo back account/card identifiers
        response.setAccountNumber(request.getAccountNumber());
        response.setDebitCardNumber(request.getDebitCardNumber());
        response.setEmailID("XXXXX@infy.com");
        response.setMobileNumber("XXXXXXXX9898");

        String type = request.getTypeOflimit() != null ? request.getTypeOflimit().toLowerCase() : "both";

        // Domestic Limits — included for Domestic or Both
        if (type.equals("domestic") || type.equals("both")) {
            response.setAtmlimit("60000");
            response.setPoslimit("51000");
            response.setEcomlimit("35000");
            response.setContDomLimit("15000");
        }

        // International Limits — included for International or Both
        if (type.equals("international") || type.equals("both")) {
            response.setAtmIntLimit("155000");
            response.setPosIntLimit("205000");
            response.setEcomIntLimit("5000");
            response.setContIntLimit("5000");
        }

        // International activation flag
        response.setActivatedForInternationalLimit(
            request.getActivatedForInternationalLimit() != null
                ? request.getActivatedForInternationalLimit() : "Y");

        // requestId — identifies the service request type
        RequestId requestId = new RequestId();
        requestId.setCodeType("AID");
        requestId.setCmCode("IDD");
        requestId.setCodeDescription("Debit Card limits");
        response.setRequestId(requestId);

        // requestStatus — current processing status from host
        RequestStatus requestStatus = new RequestStatus();
        requestStatus.setCodeType("SQU");
        requestStatus.setCmCode("SUB");
        requestStatus.setCodeDescription("Submitted to Host");
        response.setRequestStatus(requestStatus);

        LOGGER.info("[TEST] updateDebitCardLimits returning mock response");
        return ResponseEntity.ok(response);
    }

    // ==================== 3. Upgrade ATM Debit Card ====================
    //
    // POST http://localhost:8081/test/bankaccounts/upgradeAtmDebitCard
    // Content-Type: application/json
    //
    // 4 Scenarios based on typeOfAddress + debitCardType:
    //
    // Scenario 1 — typeOfAddress="Communication Address", debitCardType="Gemstone Debit Cards"
    // {
    //   "userId": "SRIRET", "bankId": "DBS",
    //   "savingsAccNumber": "624225014838", "debitCardNumber": "5166400558168317",
    //   "debitCardType": "Gemstone Debit Cards", "mobileNumber": "8054908448",
    //   "emailId": "juhi@gmail.com", "panCardDetails": "BBAPJ8519F",
    //   "typeOfAddress": "Communication Address", "commAddress": "h no 333",
    //   "city": "chd", "state": "chd", "CardTypeRadio": "COR", "nameOnCard": "JUHI",
    //   "expDebitCardType": "Sapphiro Debit Card", "minorAct": "abcc",
    //   "edcType": "Expressions Coral Debit Card", "mode": "C"
    // }
    //
    // Scenario 2 — typeOfAddress="iBOX", debitCardType="Gemstone Debit Cards"
    // {
    //   "userId": "SRIRET", "bankId": "DBS",
    //   "savingsAccNumber": "624225014838", "debitCardNumber": "5166400558168317",
    //   "debitCardType": "Gemstone Debit Cards", "mobileNumber": "8054908448",
    //   "emailId": "juhi@gmail.com", "panCardDetails": "BBAPJ8519F",
    //   "typeOfAddress": "iBOX", "iboxCity": "HYDERABAD", "iboxState": "TELANGANA",
    //   "iboxTerminal": "TELANGANA",
    //   "iboxTerminalAddress": "ICICI Bank Ltd, G-10 & 11, Amrutha Sai Residency...",
    //   "CardTypeRadio": "COR", "nameOnCard": "JUHI",
    //   "expDebitCardType": "Sapphiro Debit Card", "minorAct": "abcc",
    //   "edcType": "Expressions Coral Debit Card", "mode": "C"
    // }
    //
    // Scenario 3 — typeOfAddress="Communication Address", debitCardType="Expression Debit Cards"
    // {
    //   "userId": "SRIRET", "bankId": "DBS",
    //   "savingsAccNumber": "222301000198", "debitCardNumber": "5344240033000072",
    //   "debitCardType": "Expression Debit Cards", "mobileNumber": "9999999999",
    //   "emailId": "ICICIBANK@GMAIL.COM", "panCardDetails": "APEPJ2733M",
    //   "typeOfAddress": "Communication Address", "commAddress": "1,12",
    //   "city": "THANE", "state": "MAHARASHTRA", "CardTypeRadio": "COR",
    //   "nameOnCard": "SAMPLE", "expDebitCardType": "Expressions Sapphiro",
    //   "minorAct": "abcc", "edcType": "Expressions Sapphiro", "mode": "C"
    // }
    //
    // Scenario 4 — typeOfAddress="iBOX", debitCardType="Expression Debit Cards"
    // {
    //   "userId": "SRIRET", "bankId": "DBS",
    //   "savingsAccNumber": "222301000198", "debitCardNumber": "5344240033000072",
    //   "debitCardType": "Expression Debit Cards", "mobileNumber": "9999999999",
    //   "emailId": "ICICIBANK@GMAIL.COM", "panCardDetails": "APEPJ2733M",
    //   "typeOfAddress": "iBOX", "iboxCity": "HYDERABAD", "iboxState": "TELANGANA",
    //   "iboxTerminal": "TELANGANA",
    //   "iboxTerminalAddress": "ICICI Bank Ltd, G-10 & 11, Amrutha Sai Residency...",
    //   "CardTypeRadio": "COR", "nameOnCard": "SAMPLE",
    //   "expDebitCardType": "Expressions Sapphiro",
    //   "minorAct": "abcc", "edcType": "Expressions Sapphiro", "mode": "C"
    // }

    @PostMapping(
        value = "/upgradeAtmDebitCard",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<UpgradeAtmDebitCardResponse> upgradeAtmDebitCard(
            @RequestBody @Valid UpgradeAtmDebitCardRequest request) {

        LOGGER.info("[TEST] upgradeAtmDebitCard called — userId: {}, debitCardType: {}, typeOfAddress: {}",
                request.getUserId(), request.getDebitCardType(), request.getTypeOfAddress());

        UpgradeAtmDebitCardResponse response = new UpgradeAtmDebitCardResponse();

        // Determine requestRefNo based on debitCardType (matches document scenarios)
        boolean isGemstone = "Gemstone Debit Cards".equalsIgnoreCase(request.getDebitCardType());
        response.setRequestRefNo(isGemstone ? "SR507215" : "SR647074");

        response.setResCode("000");

        // Echo personal details back as per document (mobileNumber, emailId, panCardDetails)
        response.setUserField37(request.getMobileNumber());
        response.setUserField38(request.getEmailId());
        response.setDummyField3(request.getPanCardDetails());
        response.setMinorAct(request.getMinorAct());
        response.setTypeOfAddress(request.getTypeOfAddress());

        // Fixed classification values (same across all 4 scenarios in document)
        response.setClassification1("iBOX");
        response.setClassification2("iBOX");
        response.setMandUserField3("iBOX");

        // iBOX-specific fields — only when typeOfAddress = "iBOX"
        if ("iBOX".equalsIgnoreCase(request.getTypeOfAddress())) {
            response.setIboxCity(request.getIboxCity());
            response.setIboxState(request.getIboxState());
            response.setIboxTerminal(request.getIboxTerminal());
            response.setIboxTerminalAddress(request.getIboxTerminalAddress());
        }

        LOGGER.info("[TEST] upgradeAtmDebitCard returning response, requestRefNo: {}, resCode: {}",
                response.getRequestRefNo(), response.getResCode());
        return ResponseEntity.ok(response);
    }
}