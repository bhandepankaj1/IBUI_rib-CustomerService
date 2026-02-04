package com.icici.spring.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MiniTransactionRequest {

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    private String referenceId;

    @Pattern(regexp = "^[A-Za-z0-9]*$", message = "AccountId value is invalid")
    private String accountId;

    public MiniTransactionRequest(MiniTransactionRequest request) {
        this.bankId = request.getBankId();
        this.userId = request.getUserId();
        this.referenceId = request.getReferenceId();
    }

    public MiniTransactionRequest() {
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

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }
}
