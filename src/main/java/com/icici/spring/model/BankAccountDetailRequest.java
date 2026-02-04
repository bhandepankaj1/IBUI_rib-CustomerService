package com.icici.spring.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BankAccountDetailRequest {

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    @NotBlank
    @NotNull(message = "accountId cannot be null")
    private String accountId;

    private String referenceId;

    public BankAccountDetailRequest(BankAccountDetailRequest request) {
        this.bankId = request.getBankId();
        this.userId = request.getUserId();
        this.referenceId = request.getReferenceId();
    }

    public BankAccountDetailRequest() {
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
}
