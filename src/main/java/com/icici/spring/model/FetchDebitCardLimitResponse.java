package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FetchDebitCardLimitResponse {

    private String accountNumber;
    private String debitCardNumber;
    private String emailID;
    private String mobileNumber;
    private String cardType;

    // Domestic Limits
    private String atmLimit;
    private String posLimit;
    private String ecomLimit;
    private String contDomLimit;

    // International Limits
    private String atmIntLimit;
    private String posIntLimit;
    @JsonProperty("eComIntLimit")
    private String eComIntLimit;
    private String contIntLimit;

    // International Activation Flag
    private String activatedForInternationalLimit;

    // Domestic Flags
    private String atmDomFlag;
    private String posDomFlag;
    private String ecomDomFlag;
    private String contDomFlag;

    // International Flags
    private String atmIntFlag;
    private String posIntFlag;
    private String ecomIntFlag;
    private String contIntFlag;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getDebitCardNumber() {
        return debitCardNumber;
    }

    public void setDebitCardNumber(String debitCardNumber) {
        this.debitCardNumber = debitCardNumber;
    }

    public String getEmailID() {
        return emailID;
    }

    public void setEmailID(String emailID) {
        this.emailID = emailID;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public String getAtmLimit() {
        return atmLimit;
    }

    public void setAtmLimit(String atmLimit) {
        this.atmLimit = atmLimit;
    }

    public String getPosLimit() {
        return posLimit;
    }

    public void setPosLimit(String posLimit) {
        this.posLimit = posLimit;
    }

    public String getEcomLimit() {
        return ecomLimit;
    }

    public void setEcomLimit(String ecomLimit) {
        this.ecomLimit = ecomLimit;
    }

    public String getContDomLimit() {
        return contDomLimit;
    }

    public void setContDomLimit(String contDomLimit) {
        this.contDomLimit = contDomLimit;
    }

    public String getAtmIntLimit() {
        return atmIntLimit;
    }

    public void setAtmIntLimit(String atmIntLimit) {
        this.atmIntLimit = atmIntLimit;
    }

    public String getPosIntLimit() {
        return posIntLimit;
    }

    public void setPosIntLimit(String posIntLimit) {
        this.posIntLimit = posIntLimit;
    }

    public String geteComIntLimit() {
        return eComIntLimit;
    }

    public void seteComIntLimit(String eComIntLimit) {
        this.eComIntLimit = eComIntLimit;
    }

    public String getContIntLimit() {
        return contIntLimit;
    }

    public void setContIntLimit(String contIntLimit) {
        this.contIntLimit = contIntLimit;
    }

    public String getActivatedForInternationalLimit() {
        return activatedForInternationalLimit;
    }

    public void setActivatedForInternationalLimit(String activatedForInternationalLimit) {
        this.activatedForInternationalLimit = activatedForInternationalLimit;
    }

    public String getAtmDomFlag() {
        return atmDomFlag;
    }

    public void setAtmDomFlag(String atmDomFlag) {
        this.atmDomFlag = atmDomFlag;
    }

    public String getPosDomFlag() {
        return posDomFlag;
    }

    public void setPosDomFlag(String posDomFlag) {
        this.posDomFlag = posDomFlag;
    }

    public String getEcomDomFlag() {
        return ecomDomFlag;
    }

    public void setEcomDomFlag(String ecomDomFlag) {
        this.ecomDomFlag = ecomDomFlag;
    }

    public String getContDomFlag() {
        return contDomFlag;
    }

    public void setContDomFlag(String contDomFlag) {
        this.contDomFlag = contDomFlag;
    }

    public String getAtmIntFlag() {
        return atmIntFlag;
    }

    public void setAtmIntFlag(String atmIntFlag) {
        this.atmIntFlag = atmIntFlag;
    }

    public String getPosIntFlag() {
        return posIntFlag;
    }

    public void setPosIntFlag(String posIntFlag) {
        this.posIntFlag = posIntFlag;
    }

    public String getEcomIntFlag() {
        return ecomIntFlag;
    }

    public void setEcomIntFlag(String ecomIntFlag) {
        this.ecomIntFlag = ecomIntFlag;
    }

    public String getContIntFlag() {
        return contIntFlag;
    }

    public void setContIntFlag(String contIntFlag) {
        this.contIntFlag = contIntFlag;
    }
}
