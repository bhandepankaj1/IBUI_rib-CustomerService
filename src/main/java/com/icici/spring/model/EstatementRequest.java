package com.icici.spring.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EstatementRequest {

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    @NotBlank
    @NotNull(message = "accountType cannot be null")
    private String accountType;

    @NotBlank
    @NotNull(message = "customer id cannot be null")
    private String custActString;

    public EstatementRequest(EstatementRequest request) {
        this.bankId = request.getBankId();
        this.userId = request.getUserId();
        this.accountType = request.getAccountType();
        this.custActString = request.getCustActString();
    }

    public EstatementRequest() {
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

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getCustActString() {
        return custActString;
    }

    public void setCustActString(String custActString) {
        this.custActString = custActString;
    }
}
