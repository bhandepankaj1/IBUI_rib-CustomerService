package com.icici.spring.model;

import java.util.List;

public class DataRefundReloadResponse {

    private List<CurrencyDetail> currencyList;
    private String unusedLrsUsd;
    private String accountBalance;
    private String ccilbbpsFcAmount;
    private String ccilbbpsInrAmount;
    private String totalInrValue;
    private String discountAmount;
    private String tcsCharged;
    private String gstCharged;
    private String totalDebitAmount;
    private String requestIdentifier;
    private String temporaryURN;
    private String transactionType;
    private String errorMessage;

    public List<CurrencyDetail> getCurrencyList() {
        return currencyList;
    }

    public void setCurrencyList(List<CurrencyDetail> currencyList) {
        this.currencyList = currencyList;
    }

    public String getUnusedLrsUsd() {
        return unusedLrsUsd;
    }

    public void setUnusedLrsUsd(String unusedLrsUsd) {
        this.unusedLrsUsd = unusedLrsUsd;
    }

    public String getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(String accountBalance) {
        this.accountBalance = accountBalance;
    }

    public String getCcilbbpsFcAmount() {
        return ccilbbpsFcAmount;
    }

    public void setCcilbbpsFcAmount(String ccilbbpsFcAmount) {
        this.ccilbbpsFcAmount = ccilbbpsFcAmount;
    }

    public String getCcilbbpsInrAmount() {
        return ccilbbpsInrAmount;
    }

    public void setCcilbbpsInrAmount(String ccilbbpsInrAmount) {
        this.ccilbbpsInrAmount = ccilbbpsInrAmount;
    }

    public String getTotalInrValue() {
        return totalInrValue;
    }

    public void setTotalInrValue(String totalInrValue) {
        this.totalInrValue = totalInrValue;
    }

    public String getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(String discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String getTcsCharged() {
        return tcsCharged;
    }

    public void setTcsCharged(String tcsCharged) {
        this.tcsCharged = tcsCharged;
    }

    public String getGstCharged() {
        return gstCharged;
    }

    public void setGstCharged(String gstCharged) {
        this.gstCharged = gstCharged;
    }

    public String getTotalDebitAmount() {
        return totalDebitAmount;
    }

    public void setTotalDebitAmount(String totalDebitAmount) {
        this.totalDebitAmount = totalDebitAmount;
    }

    public String getRequestIdentifier() {
        return requestIdentifier;
    }

    public void setRequestIdentifier(String requestIdentifier) {
        this.requestIdentifier = requestIdentifier;
    }

    public String getTemporaryURN() {
        return temporaryURN;
    }

    public void setTemporaryURN(String temporaryURN) {
        this.temporaryURN = temporaryURN;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
																																																																																																									