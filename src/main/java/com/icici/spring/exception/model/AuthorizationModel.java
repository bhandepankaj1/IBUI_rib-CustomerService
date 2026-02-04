package com.icici.spring.exception.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthorizationModel {

    private String firstAuthorizationMode;
    private String secondAuthorizationMode;
    private String workFlowRequired;
    private String userIdRequired;
    private String acceptTermsAndConditions;
    private String isConfirmationMode;

    public String getFirstAuthorizationMode() {
        return firstAuthorizationMode;
    }

    public void setFirstAuthorizationMode(String firstAuthorizationMode) {
        this.firstAuthorizationMode = firstAuthorizationMode;
    }

    public String getSecondAuthorizationMode() {
        return secondAuthorizationMode;
    }

    public void setSecondAuthorizationMode(String secondAuthorizationMode) {
        this.secondAuthorizationMode = secondAuthorizationMode;
    }

    public String getWorkFlowRequired() {
        return workFlowRequired;
    }

    public void setWorkFlowRequired(String workFlowRequired) {
        this.workFlowRequired = workFlowRequired;
    }

    public String getUserIdRequired() {
        return userIdRequired;
    }

    public void setUserIdRequired(String userIdRequired) {
        this.userIdRequired = userIdRequired;
    }

    public String getAcceptTermsAndConditions() {
        return acceptTermsAndConditions;
    }

    public void setAcceptTermsAndConditions(String acceptTermsAndConditions) {
        this.acceptTermsAndConditions = acceptTermsAndConditions;
    }

    public String getIsConfirmationMode() {
        return isConfirmationMode;
    }

    public void setIsConfirmationMode(String isConfirmationMode) {
        this.isConfirmationMode = isConfirmationMode;
    }
}
