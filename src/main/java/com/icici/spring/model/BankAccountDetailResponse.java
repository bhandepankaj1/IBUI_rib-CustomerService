package com.icici.spring.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BankAccountDetailResponse {

    private String accountId;
    private String accountName;
    private String accountNickName;
    private CodeReferenceDetails accountStatus;
    private CodeReferenceDetails accountCurrency;
    private String asOfDate;
    private String accountOpenDate;
    private CodeReferenceDetails accountAccessIndicator;
    private CodeReferenceDetails parentAccountType;
    private CodeReferenceDetails accountType;
    private CodeReferenceDetails productCategory;
    private String branchCode;
    private String isJointAccount;
    private CodeReferenceDetails customerType;
    private String customerId;
    private String isPrimaryAccount;
    private String branchDesc;
    private AmountDetails sanctionLimit;
    private AmountDetails availableBalance;
    private AmountDetails effectiveAvailableBalance;
    private AmountDetails ledgerBalance;
    private String modeOfOperation;
    private String ifscCode;
    private String branchAddress;
    private String mabDisplayFlag;
    private AmountDetails mabBalance;
    private AmountDetails mabBalRequired;
    private String mabFromDate;
    private String mabToDate;
    private String interestRate;
    private AmountDetails utilizedAmount;
    private String utilizedAmountCrncyCode;
    private AmountDetails interestAmountBooked;
    private String interestCalcUpToDate;
    private String limitExpDate;
    private List<FDDetails> fdDetails;
    private String partOfConsolidatedBal;
    private AmountDetails drawingPower;

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountNickName() {
        return accountNickName;
    }

    public void setAccountNickName(String accountNickName) {
        this.accountNickName = accountNickName;
    }

    public CodeReferenceDetails getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(CodeReferenceDetails accountStatus) {
        this.accountStatus = accountStatus;
    }

    public CodeReferenceDetails getAccountCurrency() {
        return accountCurrency;
    }

    public void setAccountCurrency(CodeReferenceDetails accountCurrency) {
        this.accountCurrency = accountCurrency;
    }

    public String getAsOfDate() {
        return asOfDate;
    }

    public void setAsOfDate(String asOfDate) {
        this.asOfDate = asOfDate;
    }

    public String getAccountOpenDate() {
        return accountOpenDate;
    }

    public void setAccountOpenDate(String accountOpenDate) {
        this.accountOpenDate = accountOpenDate;
    }

    public CodeReferenceDetails getAccountAccessIndicator() {
        return accountAccessIndicator;
    }

    public void setAccountAccessIndicator(CodeReferenceDetails accountAccessIndicator) {
        this.accountAccessIndicator = accountAccessIndicator;
    }

    public CodeReferenceDetails getParentAccountType() {
        return parentAccountType;
    }

    public void setParentAccountType(CodeReferenceDetails parentAccountType) {
        this.parentAccountType = parentAccountType;
    }

    public CodeReferenceDetails getAccountType() {
        return accountType;
    }

    public void setAccountType(CodeReferenceDetails accountType) {
        this.accountType = accountType;
    }

    public CodeReferenceDetails getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(CodeReferenceDetails productCategory) {
        this.productCategory = productCategory;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getIsJointAccount() {
        return isJointAccount;
    }

    public void setIsJointAccount(String isJointAccount) {
        this.isJointAccount = isJointAccount;
    }

    public CodeReferenceDetails getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CodeReferenceDetails customerType) {
        this.customerType = customerType;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getIsPrimaryAccount() {
        return isPrimaryAccount;
    }

    public void setIsPrimaryAccount(String isPrimaryAccount) {
        this.isPrimaryAccount = isPrimaryAccount;
    }

    public String getBranchDesc() {
        return branchDesc;
    }

    public void setBranchDesc(String branchDesc) {
        this.branchDesc = branchDesc;
    }

    public AmountDetails getSanctionLimit() {
        return sanctionLimit;
    }

    public void setSanctionLimit(AmountDetails sanctionLimit) {
        this.sanctionLimit = sanctionLimit;
    }

    public AmountDetails getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(AmountDetails availableBalance) {
        this.availableBalance = availableBalance;
    }

    public AmountDetails getEffectiveAvailableBalance() {
        return effectiveAvailableBalance;
    }

    public void setEffectiveAvailableBalance(AmountDetails effectiveAvailableBalance) {
        this.effectiveAvailableBalance = effectiveAvailableBalance;
    }

    public AmountDetails getLedgerBalance() {
        return ledgerBalance;
    }

    public void setLedgerBalance(AmountDetails ledgerBalance) {
        this.ledgerBalance = ledgerBalance;
    }

    public String getModeOfOperation() {
        return modeOfOperation;
    }

    public void setModeOfOperation(String modeOfOperation) {
        this.modeOfOperation = modeOfOperation;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getBranchAddress() {
        return branchAddress;
    }

    public void setBranchAddress(String branchAddress) {
        this.branchAddress = branchAddress;
    }

    public String getMabDisplayFlag() {
        return mabDisplayFlag;
    }

    public void setMabDisplayFlag(String mabDisplayFlag) {
        this.mabDisplayFlag = mabDisplayFlag;
    }

    public AmountDetails getMabBalance() {
        return mabBalance;
    }

    public void setMabBalance(AmountDetails mabBalance) {
        this.mabBalance = mabBalance;
    }

    public AmountDetails getMabBalRequired() {
        return mabBalRequired;
    }

    public void setMabBalRequired(AmountDetails mabBalRequired) {
        this.mabBalRequired = mabBalRequired;
    }

    public String getMabFromDate() {
        return mabFromDate;
    }

    public void setMabFromDate(String mabFromDate) {
        this.mabFromDate = mabFromDate;
    }

    public String getMabToDate() {
        return mabToDate;
    }

    public void setMabToDate(String mabToDate) {
        this.mabToDate = mabToDate;
    }

    public String getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(String interestRate) {
        this.interestRate = interestRate;
    }

    public AmountDetails getUtilizedAmount() {
        return utilizedAmount;
    }

    public void setUtilizedAmount(AmountDetails utilizedAmount) {
        this.utilizedAmount = utilizedAmount;
    }

    public String getUtilizedAmountCrncyCode() {
        return utilizedAmountCrncyCode;
    }

    public void setUtilizedAmountCrncyCode(String utilizedAmountCrncyCode) {
        this.utilizedAmountCrncyCode = utilizedAmountCrncyCode;
    }

    public AmountDetails getInterestAmountBooked() {
        return interestAmountBooked;
    }

    public void setInterestAmountBooked(AmountDetails interestAmountBooked) {
        this.interestAmountBooked = interestAmountBooked;
    }

    public String getInterestCalcUpToDate() {
        return interestCalcUpToDate;
    }

    public void setInterestCalcUpToDate(String interestCalcUpToDate) {
        this.interestCalcUpToDate = interestCalcUpToDate;
    }

    public String getLimitExpDate() {
        return limitExpDate;
    }

    public void setLimitExpDate(String limitExpDate) {
        this.limitExpDate = limitExpDate;
    }

    public List<FDDetails> getFdDetails() {
        return fdDetails;
    }

    public void setFdDetails(List<FDDetails> fdDetails) {
        this.fdDetails = fdDetails;
    }

    public String getPartOfConsolidatedBal() {
        return partOfConsolidatedBal;
    }

    public void setPartOfConsolidatedBal(String partOfConsolidatedBal) {
        this.partOfConsolidatedBal = partOfConsolidatedBal;
    }

    public AmountDetails getDrawingPower() {
        return drawingPower;
    }

    public void setDrawingPower(AmountDetails drawingPower) {
        this.drawingPower = drawingPower;
    }
}
