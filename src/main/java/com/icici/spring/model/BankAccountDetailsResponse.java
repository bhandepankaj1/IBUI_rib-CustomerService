package com.icici.spring.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BankAccountDetailsResponse {

    private String accountId;
    private String accountName;
    private String accountNickName;
    private CodeReferenceDetails accountStatus;
    private CodeReferenceDetails accountCurrency;
    private String asOfDate;
    private String accountOpenDate;
    private CodeReferenceDetails parentAccountType;
    private CodeReferenceDetails accountType;
    private CodeReferenceDetails productCategory;
    private String branchCode;
    private String isJointAccount;
    private CodeReferenceDetails customerType;
    private String customerId;
    private List<BalanceDetails> balances;
    private String closureDate;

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

    public List<BalanceDetails> getBalances() {
        return balances;
    }

    public void setBalances(List<BalanceDetails> balances) {
        this.balances = balances;
    }

    public String getClosureDate() {
        return closureDate;
    }

    public void setClosureDate(String closureDate) {
        this.closureDate = closureDate;
    }
}
