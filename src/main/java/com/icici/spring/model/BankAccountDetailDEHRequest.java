package com.icici.spring.model;

public class BankAccountDetailDEHRequest {

    private String bankId;
    private String userId;
    private String accountType;
    private String customerId;
    private String accountId;
    private String referenceId;
    private String customerIdAcctIdString;
    private String transactionPeriod;
    private String transactionValue;
    private TransactionDate transactionDate;
    private Amount amount;
    private InstrumentId instrumentId;
    private String transactionRemarks;
    private String amountType;

    public BankAccountDetailDEHRequest(BankAccountDetailRequest request) {
        this.bankId = request.getBankId();
        this.userId = request.getUserId();
    }

    public BankAccountDetailDEHRequest(String bankId, String userId, String referenceId) {
        this.bankId = bankId;
        this.userId = userId;
        this.referenceId = referenceId;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
