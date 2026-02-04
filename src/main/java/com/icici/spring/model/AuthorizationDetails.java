package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthorizationDetails {

    private String userId;
    private String primaryAccessCode;
    private String secondaryAccessCode;
    private String isConfirmationMode;
    private String adaptiveAuthStatus;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPrimaryAccessCode() {
        return primaryAccessCode;
    }

    public void setPrimaryAccessCode(String primaryAccessCode) {
        this.primaryAccessCode = primaryAccessCode;
    }

    public String getSecondaryAccessCode() {
        return secondaryAccessCode;
    }

    public void setSecondaryAccessCode(String secondaryAccessCode) {
        this.secondaryAccessCode = secondaryAccessCode;
    }

    public String getIsConfirmationMode() {
        return isConfirmationMode;
    }

    public void setIsConfirmationMode(String isConfirmationMode) {
        this.isConfirmationMode = isConfirmationMode;
    }

    public String getAdaptiveAuthStatus() {
        return adaptiveAuthStatus;
    }

    public void setAdaptiveAuthStatus(String adaptiveAuthStatus) {
        this.adaptiveAuthStatus = adaptiveAuthStatus;
    }
}
