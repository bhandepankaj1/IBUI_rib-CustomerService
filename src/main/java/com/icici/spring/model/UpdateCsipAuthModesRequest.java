package com.icici.spring.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UpdateCsipAuthModesRequest {

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    private String firstAuthMode;
    private String secondAuthMode;
    private String channelId;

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

    public String getFirstAuthMode() {
        return firstAuthMode;
    }

    public void setFirstAuthMode(String firstAuthMode) {
        this.firstAuthMode = firstAuthMode;
    }

    public String getSecondAuthMode() {
        return secondAuthMode;
    }

    public void setSecondAuthMode(String secondAuthMode) {
        this.secondAuthMode = secondAuthMode;
    }

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }
}
