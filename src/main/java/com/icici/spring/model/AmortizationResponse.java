package com.icici.spring.model;

public class AmortizationResponse {

    private String responseCode;
    private String deliveryChannel;
    private String localTxnDateTime;
    private String acctCode;
    private String acctCategorisationSuccess;
    private String loanNo;
    private String reportType;

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getDeliveryChannel() {
        return deliveryChannel;
    }

    public void setDeliveryChannel(String deliveryChannel) {
        this.deliveryChannel = deliveryChannel;
    }

    public String getLocalTxnDateTime() {
        return localTxnDateTime;
    }

    public void setLocalTxnDateTime(String localTxnDateTime) {
        this.localTxnDateTime = localTxnDateTime;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getAcctCategorisationSuccess() {
        return acctCategorisationSuccess;
    }

    public void setAcctCategorisationSuccess(String acctCategorisationSuccess) {
        this.acctCategorisationSuccess = acctCategorisationSuccess;
    }

    public String getLoanNo() {
        return loanNo;
    }

    public void setLoanNo(String loanNo) {
        this.loanNo = loanNo;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }
}
