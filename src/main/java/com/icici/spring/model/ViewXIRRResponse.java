package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ViewXIRRResponse {

    private String subscriberName;
    private String pran;
    private String xirr;
    private String notionalGainLoss;
    private String currentHoldingValuation;
    private String totalWithdrawal;
    private String totalNumberContribution;
    private String totalContributionAmount;
    private String fieldErrors;
    private String fyxirr;

    public String getSubscriberName() {
        return subscriberName;
    }

    public void setSubscriberName(String subscriberName) {
        this.subscriberName = subscriberName;
    }

    public String getPran() {
        return pran;
    }

    public void setPran(String pran) {
        this.pran = pran;
    }

    public String getXirr() {
        return xirr;
    }

    public void setXirr(String xirr) {
        this.xirr = xirr;
    }

    public String getNotionalGainLoss() {
        return notionalGainLoss;
    }

    public void setNotionalGainLoss(String notionalGainLoss) {
        this.notionalGainLoss = notionalGainLoss;
    }

    public String getCurrentHoldingValuation() {
        return currentHoldingValuation;
    }

    public void setCurrentHoldingValuation(String currentHoldingValuation) {
        this.currentHoldingValuation = currentHoldingValuation;
    }

    public String getTotalWithdrawal() {
        return totalWithdrawal;
    }

    public void setTotalWithdrawal(String totalWithdrawal) {
        this.totalWithdrawal = totalWithdrawal;
    }

    public String getTotalNumberContribution() {
        return totalNumberContribution;
    }

    public void setTotalNumberContribution(String totalNumberContribution) {
        this.totalNumberContribution = totalNumberContribution;
    }

    public String getTotalContributionAmount() {
        return totalContributionAmount;
    }

    public void setTotalContributionAmount(String totalContributionAmount) {
        this.totalContributionAmount = totalContributionAmount;
    }

    public String getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(String fieldErrors) {
        this.fieldErrors = fieldErrors;
    }

    public String getFyxirr() {
        return fyxirr;
    }

    public void setFyxirr(String fyxirr) {
        this.fyxirr = fyxirr;
    }
}
