package com.icici.spring.retcustmod.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RetCustModRequest {

    private String requestUUID;

    @NotBlank(message = "userId is mandatory")
    private String userId;

    @NotNull(message = "custId is mandatory")
    private Long custId;

    private String email;

    private String prefFlag;

    private Long phoneNumCountryCode;

    private Long phoneNumLocalCode;

    public String getRequestUUID() {
        return requestUUID;
    }

    public void setRequestUUID(String requestUUID) {
        this.requestUUID = requestUUID;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Long getCustId() {
        return custId;
    }

    public void setCustId(Long custId) {
        this.custId = custId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPrefFlag() {
        return prefFlag;
    }

    public void setPrefFlag(String prefFlag) {
        this.prefFlag = prefFlag;
    }

    public Long getPhoneNumCountryCode() {
        return phoneNumCountryCode;
    }

    public void setPhoneNumCountryCode(Long phoneNumCountryCode) {
        this.phoneNumCountryCode = phoneNumCountryCode;
    }

    public Long getPhoneNumLocalCode() {
        return phoneNumLocalCode;
    }

    public void setPhoneNumLocalCode(Long phoneNumLocalCode) {
        this.phoneNumLocalCode = phoneNumLocalCode;
    }
}
