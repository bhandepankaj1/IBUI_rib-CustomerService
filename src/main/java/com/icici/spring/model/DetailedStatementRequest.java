package com.icici.spring.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DetailedStatementRequest {

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    private String referenceId;

    @NotBlank
    private String accountId;

    @NotNull(message = "transaction value cannot be null")
    private String transactionValue;

    private TransactionDate transactionDate;
    private Amount amount;
    private InstrumentId instrumentId;
    private String transactionRemarks;
    private String amountType;
    private String transactionPeriod;

    public DetailedStatementRequest(DetailedStatementRequest request) {
        this.bankId = request.getBankId();
        this.userId = request.getUserId();
        this.referenceId = request.getReferenceId();
        this.transactionValue = request.getTransactionValue();
        this.transactionDate = request.getTransactionDate();
        this.amount = request.getAmount();
        this.instrumentId = request.getInstrumentId();
        this.transactionRemarks = request.getTransactionRemarks();
        this.amountType = request.getAmountType();
        this.transactionPeriod = request.getTransactionPeriod();
    }

    public DetailedStatementRequest() {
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

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getTransactionValue() {
        return transactionValue;
    }

    public void setTransactionValue(String transactionValue) {
        this.transactionValue = transactionValue;
    }

    public TransactionDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(TransactionDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Amount getAmount() {
        return amount;
    }

    public void setAmount(Amount amount) {
        this.amount = amount;
    }

    public InstrumentId getInstrumentId() {
        return instrumentId;
    }

    public void setInstrumentId(InstrumentId instrumentId) {
        this.instrumentId = instrumentId;
    }

    public String getTransactionRemarks() {
        return transactionRemarks;
    }

    public void setTransactionRemarks(String transactionRemarks) {
        this.transactionRemarks = transactionRemarks;
    }

    public String getAmountType() {
        return amountType;
    }

    public void setAmountType(String amountType) {
        this.amountType = amountType;
    }

    public String getTransactionPeriod() {
        return transactionPeriod;
    }

    public void setTransactionPeriod(String transactionPeriod) {
        this.transactionPeriod = transactionPeriod;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }
}
