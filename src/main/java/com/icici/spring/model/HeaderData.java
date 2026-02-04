package com.icici.spring.model;

public class HeaderData {

    private Boolean isConfirmationMode = Boolean.FALSE;
    private String primaryAccessCode;
    private String secondaryAccessCode;
    private Boolean isPrimaryAccessRequired = Boolean.FALSE;
    private Boolean isSecondaryAccessRequired = Boolean.FALSE;
    private Boolean isUserIdRequired = Boolean.FALSE;
    private String ipAddress;
    private String deviceType;
    private String deviceId;
    private String machineFingerPrint;
    private String adaptiveAuthStatus;
    private String userId;

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getMachineFingerPrint() {
        return machineFingerPrint;
    }

    public void setMachineFingerPrint(String machineFingerPrint) {
        this.machineFingerPrint = machineFingerPrint;
    }

    public String getAdaptiveAuthStatus() {
        return adaptiveAuthStatus;
    }

    public void setAdaptiveAuthStatus(String adaptiveAuthStatus) {
        this.adaptiveAuthStatus = adaptiveAuthStatus;
    }

    public Boolean getIsConfirmationMode() {
        return isConfirmationMode;
    }

    public void setIsConfirmationMode(Boolean isConfirmationMode) {
        this.isConfirmationMode = isConfirmationMode;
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

    public Boolean getIsPrimaryAccessRequired() {
        return isPrimaryAccessRequired;
    }

    public void setIsPrimaryAccessRequired(Boolean isPrimaryAccessRequired) {
        this.isPrimaryAccessRequired = isPrimaryAccessRequired;
    }

    public Boolean getIsSecondaryAccessRequired() {
        return isSecondaryAccessRequired;
    }

    public void setIsSecondaryAccessRequired(Boolean isSecondaryAccessRequired) {
        this.isSecondaryAccessRequired = isSecondaryAccessRequired;
    }

    public Boolean getIsUserIdRequired() {
        return isUserIdRequired;
    }

    public void setIsUserIdRequired(Boolean isUserIdRequired) {
        this.isUserIdRequired = isUserIdRequired;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
