package com.icici.spring.model;

import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateDebitCardLimitRequest {

    private static final Logger log = LoggerFactory.getLogger(UpdateDebitCardLimitRequest.class);

    private String requestUUID;

    @NotBlank(message = "userId is mandatory")
    private String userId;

    @NotBlank(message = "bankId is mandatory")
    private String bankId;

    @NotBlank(message = "accountNumber is mandatory")
    private String accountNumber;

    @NotBlank(message = "debitCardNumber is mandatory")
    private String debitCardNumber;

    @NotBlank(message = "limitChange is mandatory")
    private String limitChange;

    @NotBlank(message = "typeOflimit is mandatory")
    private String typeOflimit;

    // Optional fields - Domestic Limits
    private String limitForCW;
    private String limitForRT;
    private String limitForET;
    private String limitForCP;

    // Optional fields - International Limits
    private String ilimitForCW;
    private String ilimitForRT;
    private String ilimitForET;
    private String ilimitForCP;

    // Optional fields - Domestic Flags
    private String atmDomesticFlag;
    private String posDomesticFlag;
    private String ecomDomesticFlag;
    private String nfcDomesticFlag;

    // Optional fields - International Flags
    private String atmInternationalFlag;
    private String posInternationalFlag;
    private String ecomInternationalFlag;
    private String nfcInternationalFlag;

    // Optional fields - Others
    private String emailID;
    private String activatedForInternationalLimit;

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

    public String getLimitChange() {
        return limitChange;
    }

    public void setLimitChange(String limitChange) {
        this.limitChange = limitChange;
    }

    public String getTypeOflimit() {
        return typeOflimit;
    }

    public void setTypeOflimit(String typeOflimit) {
        this.typeOflimit = typeOflimit;
    }

    public String getLimitForCW() {
        return limitForCW;
    }

    public void setLimitForCW(String limitForCW) {
        this.limitForCW = limitForCW;
    }

    public String getLimitForRT() {
        return limitForRT;
    }

    public void setLimitForRT(String limitForRT) {
        this.limitForRT = limitForRT;
    }

    public String getLimitForET() {
        return limitForET;
    }

    public void setLimitForET(String limitForET) {
        this.limitForET = limitForET;
    }

    public String getLimitForCP() {
        return limitForCP;
    }

    public void setLimitForCP(String limitForCP) {
        this.limitForCP = limitForCP;
    }

    public String getIlimitForCW() {
        return ilimitForCW;
    }

    public void setIlimitForCW(String ilimitForCW) {
        this.ilimitForCW = ilimitForCW;
    }

    public String getIlimitForRT() {
        return ilimitForRT;
    }

    public void setIlimitForRT(String ilimitForRT) {
        this.ilimitForRT = ilimitForRT;
    }

    public String getIlimitForET() {
        return ilimitForET;
    }

    public void setIlimitForET(String ilimitForET) {
        this.ilimitForET = ilimitForET;
    }

    public String getIlimitForCP() {
        return ilimitForCP;
    }

    public void setIlimitForCP(String ilimitForCP) {
        this.ilimitForCP = ilimitForCP;
    }

    public String getAtmDomesticFlag() {
        return atmDomesticFlag;
    }

    public void setAtmDomesticFlag(String atmDomesticFlag) {
        this.atmDomesticFlag = atmDomesticFlag;
    }

    public String getPosDomesticFlag() {
        return posDomesticFlag;
    }

    public void setPosDomesticFlag(String posDomesticFlag) {
        this.posDomesticFlag = posDomesticFlag;
    }

    public String getEcomDomesticFlag() {
        return ecomDomesticFlag;
    }

    public void setEcomDomesticFlag(String ecomDomesticFlag) {
        this.ecomDomesticFlag = ecomDomesticFlag;
    }

    public String getNfcDomesticFlag() {
        return nfcDomesticFlag;
    }

    public void setNfcDomesticFlag(String nfcDomesticFlag) {
        this.nfcDomesticFlag = nfcDomesticFlag;
    }

    public String getAtmInternationalFlag() {
        return atmInternationalFlag;
    }

    public void setAtmInternationalFlag(String atmInternationalFlag) {
        this.atmInternationalFlag = atmInternationalFlag;
    }

    public String getPosInternationalFlag() {
        return posInternationalFlag;
    }

    public void setPosInternationalFlag(String posInternationalFlag) {
        this.posInternationalFlag = posInternationalFlag;
    }

    public String getEcomInternationalFlag() {
        return ecomInternationalFlag;
    }

    public void setEcomInternationalFlag(String ecomInternationalFlag) {
        this.ecomInternationalFlag = ecomInternationalFlag;
    }

    public String getNfcInternationalFlag() {
        return nfcInternationalFlag;
    }

    public void setNfcInternationalFlag(String nfcInternationalFlag) {
        this.nfcInternationalFlag = nfcInternationalFlag;
    }

    public String getEmailID() {
        return emailID;
    }

    public void setEmailID(String emailID) {
        this.emailID = emailID;
    }

    public String getActivatedForInternationalLimit() {
        return activatedForInternationalLimit;
    }

    public void setActivatedForInternationalLimit(String activatedForInternationalLimit) {
        this.activatedForInternationalLimit = activatedForInternationalLimit;
    }
}
