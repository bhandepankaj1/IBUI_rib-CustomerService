package com.icici.spring.model;

public class Currency {

    private String exchangeRate;
    private String currencyCode;
    private String currencyUnit;
    private String cardBalance;
    private String indicativeAmount;

    public String getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(String exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCurrencyUnit() {
        return currencyUnit;
    }

    public void setCurrencyUnit(String currencyUnit) {
        this.currencyUnit = currencyUnit;
    }

    public String getCardBalance() {
        return cardBalance;
    }

    public void setCardBalance(String cardBalance) {
        this.cardBalance = cardBalance;
    }

    public String getIndicativeAmount() {
        return indicativeAmount;
    }

    public void setIndicativeAmount(String indicativeAmount) {
        this.indicativeAmount = indicativeAmount;
    }
}
