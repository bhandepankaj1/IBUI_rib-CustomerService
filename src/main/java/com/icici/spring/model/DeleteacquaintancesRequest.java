package com.icici.spring.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class DeleteacquaintancesRequest {

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    private String acquaintanceId;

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

    public String getAcquaintanceId() {
        return acquaintanceId;
    }

    public void setAcquaintanceId(String acquaintanceId) {
        this.acquaintanceId = acquaintanceId;
    }
}
