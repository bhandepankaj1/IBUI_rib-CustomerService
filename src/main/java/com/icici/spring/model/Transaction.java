package com.icici.spring.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Transaction {

    @NotBlank
    @NotNull(message = "valueDate cannot be null")
    private String valueDate;

    @NotBlank
    @NotNull(message = "transactionDate cannot be null")
    private String transactionDate;

    @NotBlank
    @NotNull(message = "transactionRemarks cannot be null")
    private String transactionRemarks;

    @NotBlank
    @NotNull(message = "withdrawlAmount cannot be null")
    private String withdrawlAmount;

    public String getValueDate() {
        return valueDate;
    }

    public void setValueDate(String valueDate) {
        this.valueDate = valueDate;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionRemarks() {
        return transactionRemarks;
    }

    public void setTransactionRemarks(String transactionRemarks) {
        this.transactionRemarks = transactionRemarks;
    }

    public String getWithdrawlAmount() {
        return withdrawlAmount;
    }

    public void setWithdrawlAmount(String withdrawlAmount) {
        this.withdrawlAmount = withdrawlAmount;
    }
}
