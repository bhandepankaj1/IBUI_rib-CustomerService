package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UEDTData {

    private String accountId;
    private String bankCode;
    private String branchCode;
    private String accountType;
    private String nickName;
    private String currency;
    private String accountName;
    private String modeOfOperation;
    private String isJointAccount;
    private String accountDisplayName;
    private String accountIndex;
    private String customerType;
    private String customerID;
    private String subsidiaryId;
    private String customerName;
    private String code;
    private String accountNickName;
    private String fundAccessIndicator;
    private String accountStatus;
    private String accountCategory;
    private String groupId;

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }
}
