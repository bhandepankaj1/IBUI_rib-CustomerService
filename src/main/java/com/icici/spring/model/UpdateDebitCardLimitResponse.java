package com.icici.spring.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateDebitCardLimitResponse {

    private static final Logger log = LoggerFactory.getLogger(UpdateDebitCardLimitResponse.class);

    private RequestId requestId;
    private RequestStatus requestStatus;

    private String accountNumber;
    private String debitCardNumber;
    private String emailID;
    private String mobileNumber;

    // Domestic Limits
    private String atmlimit;
    private String poslimit;
    private String ecomlimit;
    private String contDomLimit;

    // International Limits
    private String atmIntLimit;
    private String posIntLimit;
    private String ecomIntLimit;
    private String contIntLimit;

    // International Activation Flag
    private String activatedForInternationalLimit;

    // Getters and Setters
    public RequestId getRequestId() {
        return requestId;
    }

    public void setRequestId(RequestId requestId) {
        this.requestId = requestId;
    }

    public RequestStatus getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(RequestStatus requestStatus) {
        this.requestStatus = requestStatus;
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

    public String getAtmlimit() {
        return atmlimit;
    }

    public void setAtmlimit(String atmlimit) {
        this.atmlimit = atmlimit;
    }

    public String getPoslimit() {
        return poslimit;
    }

    public void setPoslimit(String poslimit) {
        this.poslimit = poslimit;
    }

    public String getEcomlimit() {
        return ecomlimit;
    }

    public void setEcomlimit(String ecomlimit) {
        this.ecomlimit = ecomlimit;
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

    public String getEcomIntLimit() {
        return ecomIntLimit;
    }

    public void setEcomIntLimit(String ecomIntLimit) {
        this.ecomIntLimit = ecomIntLimit;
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
}
