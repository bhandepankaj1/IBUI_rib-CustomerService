package com.icici.spring.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpgradeCardRequest {

    private static final Logger log = LoggerFactory.getLogger(UpgradeCardRequest.class);

    private String userId;
    private String bankId;
    private String savingsAccNumber;
    private String debitCardNumber;
    private String debitCardType;
    private String mobileNumber;
    private String emailId;
    private String panCardDetails;
    private String nameOnCard;
    private String minorAct;
    private String CardTypeRadio;
    private String expDebitCardType;
    private String edcType;
    private String typeOfAddress;
    private String commAddress;
    private String city;
    private String state;
    private String iboxCity;
    private String iboxState;
    private String iboxTerminal;
    private String iboxTerminalAddress;
    private String mode;
    private String addrType;

    public UpgradeCardRequest() {}

    public UpgradeCardRequest(String userId, String bankId, String savingsAccNumber,
                             String debitCardNumber, String debitCardType, String mobileNumber,
                             String emailId, String panCardDetails, String nameOnCard,
                             String minorAct, String mode) {
        this.userId = userId;
        this.bankId = bankId;
        this.savingsAccNumber = savingsAccNumber;
        this.debitCardNumber = debitCardNumber;
        this.debitCardType = debitCardType;
        this.mobileNumber = mobileNumber;
        this.emailId = emailId;
        this.panCardDetails = panCardDetails;
        this.nameOnCard = nameOnCard;
        this.minorAct = minorAct;
        this.mode = mode;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getBankId() { return bankId; }
    public void setBankId(String bankId) { this.bankId = bankId; }

    public String getSavingsAccNumber() { return savingsAccNumber; }
    public void setSavingsAccNumber(String savingsAccNumber) { this.savingsAccNumber = savingsAccNumber; }

    public String getDebitCardNumber() { return debitCardNumber; }
    public void setDebitCardNumber(String debitCardNumber) { this.debitCardNumber = debitCardNumber; }

    public String getDebitCardType() { return debitCardType; }
    public void setDebitCardType(String debitCardType) { this.debitCardType = debitCardType; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }

    public String getPanCardDetails() { return panCardDetails; }
    public void setPanCardDetails(String panCardDetails) { this.panCardDetails = panCardDetails; }

    public String getNameOnCard() { return nameOnCard; }
    public void setNameOnCard(String nameOnCard) { this.nameOnCard = nameOnCard; }

    public String getMinorAct() { return minorAct; }
    public void setMinorAct(String minorAct) { this.minorAct = minorAct; }

    public String getCardTypeRadio() { return CardTypeRadio; }
    public void setCardTypeRadio(String cardTypeRadio) { CardTypeRadio = cardTypeRadio; }

    public String getExpDebitCardType() { return expDebitCardType; }
    public void setExpDebitCardType(String expDebitCardType) { this.expDebitCardType = expDebitCardType; }

    public String getEdcType() { return edcType; }
    public void setEdcType(String edcType) { this.edcType = edcType; }

    public String getTypeOfAddress() { return typeOfAddress; }
    public void setTypeOfAddress(String typeOfAddress) { this.typeOfAddress = typeOfAddress; }

    public String getCommAddress() { return commAddress; }
    public void setCommAddress(String commAddress) { this.commAddress = commAddress; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getIboxCity() { return iboxCity; }
    public void setIboxCity(String iboxCity) { this.iboxCity = iboxCity; }

    public String getIboxState() { return iboxState; }
    public void setIboxState(String iboxState) { this.iboxState = iboxState; }

    public String getIboxTerminal() { return iboxTerminal; }
    public void setIboxTerminal(String iboxTerminal) { this.iboxTerminal = iboxTerminal; }

    public String getIboxTerminalAddress() { return iboxTerminalAddress; }
    public void setIboxTerminalAddress(String iboxTerminalAddress) { this.iboxTerminalAddress = iboxTerminalAddress; }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public String getAddrType() { return addrType; }
    public void setAddrType(String addrType) { this.addrType = addrType; }

    @Override
    public String toString() {
        return "UpgradeCardRequest{" +
                "userId='" + userId + '\'' +
                ", bankId='" + bankId + '\'' +
                ", savingsAccNumber='" + savingsAccNumber + '\'' +
                ", debitCardNumber='" + debitCardNumber + '\'' +
                ", debitCardType='" + debitCardType + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", emailId='" + emailId + '\'' +
                ", mode='" + mode + '\'' +
                '}';
    }
}
