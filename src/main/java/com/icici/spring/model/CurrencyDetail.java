package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CurrencyDetail {

    private String currencyCode;
    private String exchangeRate;
    private String exchangeRateInitial;
    private String exchangeRateUSD;
    private String inrAmount;
    private String cardBalance;

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(String exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public String getExchangeRateInitial() {
        return exchangeRateInitial;
    }

    public void setExchangeRateInitial(String exchangeRateInitial) {
        this.exchangeRateInitial = exchangeRateInitial;
    }

    public String getExchangeRateUSD() {
        return exchangeRateUSD;
    }

    public void setExchangeRateUSD(String exchangeRateUSD) {
        this.exchangeRateUSD = exchangeRateUSD;
    }

    public String getInrAmount() {
        return inrAmount;
    }

    public void setInrAmount(String inrAmount) {
        this.inrAmount = inrAmount;
    }

    public String getCardBalance() {
        return cardBalance;
    }

    public void setCardBalance(String cardBalance) {
        this.cardBalance = cardBalance;
    }
}
