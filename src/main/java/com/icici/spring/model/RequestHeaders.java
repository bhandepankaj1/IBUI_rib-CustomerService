package com.icici.spring.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RequestHeaders {

    private AuthorizationDetails authorizationDetails;
    private String ipAddress;
    private String deviceType;
    private String deviceId;
    private String machineFingerPrint;

    public RequestHeaders(AuthorizationDetails authorizationDetails) {
        super();
        this.authorizationDetails = authorizationDetails;
    }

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

    public AuthorizationDetails getAuthorizationDetails() {
        return authorizationDetails;
    }

    public void setAuthorizationDetails(AuthorizationDetails authorizationDetails) {
        this.authorizationDetails = authorizationDetails;
    }
}
