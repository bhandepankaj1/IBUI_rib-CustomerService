package com.icici.spring.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CardLimitRequest {

	private static final Logger log = LoggerFactory.getLogger(CardLimitRequest.class);

	private String userId;
	private String bankId;
	private String accountNumber;
	private String debitCardNumber;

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

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getDebitCardNumber() {
		return debitCardNumber;
	}

	public void setDebitCardNumber(String debitCardNumber) {
		this.debitCardNumber = debitCardNumber;
	}
}
