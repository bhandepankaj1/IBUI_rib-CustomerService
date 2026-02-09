package com.icici.spring.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class ChangePasswordRequest {

    @NotBlank
    @NotNull(message = "userId cannot be null")
    private String userId;

    @NotBlank
    @NotNull(message = "bankId cannot be null")
    private String bankId;

    private String changePasswordOption;
    private SignOnPasswordDetails signOnPasswordDetails;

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

    public String getChangePasswordOption() {
        return changePasswordOption;
    }

    public void setChangePasswordOption(String changePasswordOption) {
        this.changePasswordOption = changePasswordOption;
    }

    public SignOnPasswordDetails getSignOnPasswordDetails() {
        return signOnPasswordDetails;
    }

    public void setSignOnPasswordDetails(SignOnPasswordDetails signOnPasswordDetails) {
        this.signOnPasswordDetails = signOnPasswordDetails;
    }
}
