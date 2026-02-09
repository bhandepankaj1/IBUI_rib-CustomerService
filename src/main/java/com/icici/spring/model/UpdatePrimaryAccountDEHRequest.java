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

    public String getCalendarType() {
		return calendarType;
	}

	public void setCalendarType(String calendarType) {
		this.calendarType = calendarType;
	}

	public String getDateFormat() {
		return dateFormat;
	}

	public void setDateFormat(String dateFormat) {
		this.dateFormat = dateFormat;
	}

	public String getAmountFormat() {
		return amountFormat;
	}

	public void setAmountFormat(String amountFormat) {
		this.amountFormat = amountFormat;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getPrimaryAccountNumber() {
		return primaryAccountNumber;
	}

	public void setPrimaryAccountNumber(String primaryAccountNumber) {
		this.primaryAccountNumber = primaryAccountNumber;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	public String getAccountFormat() {
		return accountFormat;
	}

	public void setAccountFormat(String accountFormat) {
		this.accountFormat = accountFormat;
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
