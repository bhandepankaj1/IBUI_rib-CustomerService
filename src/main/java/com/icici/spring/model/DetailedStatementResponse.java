package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DetailedStatementResponse {

    private String transactionDate;
    private CodeReferenceDetails amountType;
    private AmountDetails amount;
    private String transactionRemarks;
    private AmountDetails transactionBalance;
    private String valueDate;
    private String transactionId;
    private String instrumentId;

    public CodeReferenceDetails getAmountType() {
        return amountType;
    }

    public void setAmountType(CodeReferenceDetails amountType) {
        this.amountType = amountType;
    }

    public AmountDetails getAmount() {
        return amount;
    }

    public void setAmount(AmountDetails amount) {
        this.amount = amount;
    }

    public String getTransactionRemarks() {
        return transactionRemarks;
    }

    public void setTransactionRemarks(String transactionRemarks) {
        this.transactionRemarks = transactionRemarks;
    }

    public AmountDetails getTransactionBalance() {
        return transactionBalance;
    }

    public void setTransactionBalance(AmountDetails transactionBalance) {
        this.transactionBalance = transactionBalance;
    }

    public String getValueDate() {
        return valueDate;
    }

    public void setValueDate(String valueDate) {
        this.valueDate = valueDate;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getInstrumentId() {
        return instrumentId;
    }

    public void setInstrumentId(String instrumentId) {
        this.instrumentId = instrumentId;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }
}
