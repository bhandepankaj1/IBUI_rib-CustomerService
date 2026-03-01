package com.icici.spring.model;

import jakarta.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpgradeAtmDebitCardRequest {

    private static final Logger log = LoggerFactory.getLogger(UpgradeAtmDebitCardRequest.class);

    private String requestUUID;

    @NotBlank(message = "userId is mandatory")
    private String userId;

    @NotBlank(message = "bankId is mandatory")
    private String bankId;

    @NotBlank(message = "savingsAccNumber is mandatory")
    private String savingsAccNumber;

    @NotBlank(message = "debitCardNumber is mandatory")
    private String debitCardNumber;

    @NotBlank(message = "debitCardType is mandatory")
    private String debitCardType;

    @NotBlank(message = "mobileNumber is mandatory")
    private String mobileNumber;

    @NotBlank(message = "emailId is mandatory")
    private String emailId;

    @NotBlank(message = "panCardDetails is mandatory")
    private String panCardDetails;

    @NotBlank(message = "CardTypeRadio is mandatory")
    @JsonProperty("CardTypeRadio")
    private String CardTypeRadio;

    @NotBlank(message = "nameOnCard is mandatory")
    private String nameOnCard;

    @NotBlank(message = "expDebitCardType is mandatory")
    private String expDebitCardType;

    @NotBlank(message = "minorAct is mandatory")
    private String minorAct;

    @NotBlank(message = "edcType is mandatory")
    private String edcType;

    @NotBlank(message = "mode is mandatory")
    private String mode;

    // Type of Address - determines which conditional fields are required
    @NotBlank(message = "typeOfAddress is mandatory")
    private String typeOfAddress;
    private String addrType;

    // Conditional fields for "Communication Address"
    private String commAddress;
    private String city;
    private String state;

    // Conditional fields for "iBOX"
    private String iboxCity;
    private String iboxState;
    private String iboxTerminal;
    private String iboxTerminalAddress;

    // Getters and Setters
    public String getRequestUUID() {
        return requestUUID;
    }

    public void setRequestUUID(String requestUUID) {
        this.requestUUID = requestUUID;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public String getSavingsAccNumber() {
        return savingsAccNumber;
    }

    public void setSavingsAccNumber(String savingsAccNumber) {
        this.savingsAccNumber = savingsAccNumber;
    }

    public String getDebitCardNumber() {
        return debitCardNumber;
    }

    public void setDebitCardNumber(String debitCardNumber) {
        this.debitCardNumber = debitCardNumber;
    }

    public String getDebitCardType() {
        return debitCardType;
    }

    public void setDebitCardType(String debitCardType) {
        this.debitCardType = debitCardType;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPanCardDetails() {
        return panCardDetails;
    }

    public void setPanCardDetails(String panCardDetails) {
        this.panCardDetails = panCardDetails;
    }

    public String getCardTypeRadio() {
        return CardTypeRadio;
    }

    public void setCardTypeRadio(String cardTypeRadio) {
        this.CardTypeRadio = cardTypeRadio;
    }

    public String getNameOnCard() {
        return nameOnCard;
    }

    public void setNameOnCard(String nameOnCard) {
        this.nameOnCard = nameOnCard;
    }

    public String getExpDebitCardType() {
        return expDebitCardType;
    }

    public void setExpDebitCardType(String expDebitCardType) {
        this.expDebitCardType = expDebitCardType;
    }

    public String getMinorAct() {
        return minorAct;
    }

    public void setMinorAct(String minorAct) {
        this.minorAct = minorAct;
    }

    public String getEdcType() {
        return edcType;
    }

    public void setEdcType(String edcType) {
        this.edcType = edcType;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getTypeOfAddress() {
        return typeOfAddress;
    }

    public void setTypeOfAddress(String typeOfAddress) {
        this.typeOfAddress = typeOfAddress;
    }

    public String getAddrType() {
        return addrType;
    }

    public void setAddrType(String addrType) {
        this.addrType = addrType;
    }

    public String getCommAddress() {
        return commAddress;
    }

    public void setCommAddress(String commAddress) {
        this.commAddress = commAddress;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getIboxCity() {
        return iboxCity;
    }

    public void setIboxCity(String iboxCity) {
        this.iboxCity = iboxCity;
    }

    public String getIboxState() {
        return iboxState;
    }

    public void setIboxState(String iboxState) {
        this.iboxState = iboxState;
    }

    public String getIboxTerminal() {
        return iboxTerminal;
    }

    public void setIboxTerminal(String iboxTerminal) {
        this.iboxTerminal = iboxTerminal;
    }

    public String getIboxTerminalAddress() {
        return iboxTerminalAddress;
    }

    public void setIboxTerminalAddress(String iboxTerminalAddress) {
        this.iboxTerminalAddress = iboxTerminalAddress;
    }
}
