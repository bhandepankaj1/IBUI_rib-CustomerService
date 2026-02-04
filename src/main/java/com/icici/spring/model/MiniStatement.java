package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MiniStatement {

    private String transactionDate;
    private CodeReferenceDetails amountType;
    private AmountDetails amount;
    private String transactionRemarks;
    private String miniStatementPDF;
    private AmountDetails availableBalance;
    private AmountDetails ledgerBalance;
    private AmountDetails effectiveAvailableBalance;
    private AmountDetails floatBalance;
    private AmountDetails lienBalance;
    private AmountDetails unclearBalance;
    private String accountNickName;
    private CodeReferenceDetails accountCurrency;
    private CodeReferenceDetails accountType;
    private AmountDetails transactionBalance;
    private AmountDetails lastTransactionBalance;

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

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

    public String getMiniStatementPDF() {
        return miniStatementPDF;
    }

    public void setMiniStatementPDF(String miniStatementPDF) {
        this.miniStatementPDF = miniStatementPDF;
    }

    public AmountDetails getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(AmountDetails availableBalance) {
        this.availableBalance = availableBalance;
    }

    public AmountDetails getLedgerBalance() {
        return ledgerBalance;
    }

    public void setLedgerBalance(AmountDetails ledgerBalance) {
        this.ledgerBalance = ledgerBalance;
    }

    public AmountDetails getEffectiveAvailableBalance() {
        return effectiveAvailableBalance;
    }

    public void setEffectiveAvailableBalance(AmountDetails effectiveAvailableBalance) {
        this.effectiveAvailableBalance = effectiveAvailableBalance;
    }

    public AmountDetails getFloatBalance() {
        return floatBalance;
    }

    public void setFloatBalance(AmountDetails floatBalance) {
        this.floatBalance = floatBalance;
    }

    public AmountDetails getLienBalance() {
        return lienBalance;
    }

    public void setLienBalance(AmountDetails lienBalance) {
        this.lienBalance = lienBalance;
    }

    public AmountDetails getUnclearBalance() {
        return unclearBalance;
    }

    public void setUnclearBalance(AmountDetails unclearBalance) {
        this.unclearBalance = unclearBalance;
    }

    public String getAccountNickName() {
        return accountNickName;
    }

    public void setAccountNickName(String accountNickName) {
        this.accountNickName = accountNickName;
    }

    public CodeReferenceDetails getAccountCurrency() {
        return accountCurrency;
    }

    public void setAccountCurrency(CodeReferenceDetails accountCurrency) {
        this.accountCurrency = accountCurrency;
    }

    public CodeReferenceDetails getAccountType() {
        return accountType;
    }

    public void setAccountType(CodeReferenceDetails accountType) {
        this.accountType = accountType;
    }

    public AmountDetails getTransactionBalance() {
        return transactionBalance;
    }

    public void setTransactionBalance(AmountDetails transactionBalance) {
        this.transactionBalance = transactionBalance;
    }

    public AmountDetails getLastTransactionBalance() {
        return lastTransactionBalance;
    }

    public void setLastTransactionBalance(AmountDetails lastTransactionBalance) {
        this.lastTransactionBalance = lastTransactionBalance;
    }
}
