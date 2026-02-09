package com.icici.spring.model;

public class BankAccountDetailDEHRequest {

    private String bankId;
    private String userId;
    private String accountType;
    private String customerId;
    private String accountId;
    private String referenceId;
    private String customerIdAcctIdString;
    private String transactionPeriod;
    private String transactionValue;
    private TransactionDate transactionDate;
    private Amount amount;
    private InstrumentId instrumentId;
    private String transactionRemarks;
    private String amountType;

    public BankAccountDetailDEHRequest() {
    }

    public BankAccountDetailDEHRequest(BankAccountDetailRequest request) {
        this.bankId = request.getBankId();
        this.userId = request.getUserId();
    }

    public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getCustomerIdAcctIdString() {
		return customerIdAcctIdString;
	}

	public void setCustomerIdAcctIdString(String customerIdAcctIdString) {
		this.customerIdAcctIdString = customerIdAcctIdString;
	}

	public String getTransactionPeriod() {
		return transactionPeriod;
	}

	public void setTransactionPeriod(String transactionPeriod) {
		this.transactionPeriod = transactionPeriod;
	}

	public String getTransactionValue() {
		return transactionValue;
	}

	public void setTransactionValue(String transactionValue) {
		this.transactionValue = transactionValue;
	}

	public TransactionDate getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(TransactionDate transactionDate) {
		this.transactionDate = transactionDate;
	}

	public Amount getAmount() {
		return amount;
	}

	public void setAmount(Amount amount) {
		this.amount = amount;
	}

	public InstrumentId getInstrumentId() {
		return instrumentId;
	}

	public void setInstrumentId(InstrumentId instrumentId) {
		this.instrumentId = instrumentId;
	}

	public String getTransactionRemarks() {
		return transactionRemarks;
	}

	public void setTransactionRemarks(String transactionRemarks) {
		this.transactionRemarks = transactionRemarks;
	}

	public String getAmountType() {
		return amountType;
	}

	public void setAmountType(String amountType) {
		this.amountType = amountType;
	}

	public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
