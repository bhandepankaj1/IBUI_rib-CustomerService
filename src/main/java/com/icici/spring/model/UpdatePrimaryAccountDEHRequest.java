package com.icici.spring.model;

public class UpdatePrimaryAccountDEHRequest {

    private String userId;
    private String bankId;
    private String calendarType;
    private String dateFormat;
    private String amountFormat;
    private String language;
    private String primaryAccountNumber;
    private String nickName;
    private String accountFormat;

    public UpdatePrimaryAccountDEHRequest(UpdatePrimaryAccountRequest request) {
        this.userId = request.getUserId();
        this.bankId = request.getBankId();
        this.calendarType = request.getCalendarType();
        this.dateFormat = request.getDateFormat();
        this.amountFormat = request.getAmountFormat();
        this.language = request.getLanguage();
        this.primaryAccountNumber = request.getPrimaryAccountNumber();
        this.nickName = request.getNickName();
        this.accountFormat = request.getAccountFormat();
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }
}
