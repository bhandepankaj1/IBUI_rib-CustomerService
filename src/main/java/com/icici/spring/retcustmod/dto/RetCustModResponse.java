package com.icici.spring.retcustmod.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RetCustModResponse {

    @JsonProperty("MessageType")
    private String messageType;

    @JsonProperty("ProcCode")
    private String procCode;

    @JsonProperty("ActCode")
    private String actCode;

    @JsonProperty("FIXML")
    private Object fixml;

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getProcCode() {
        return procCode;
    }

    public void setProcCode(String procCode) {
        this.procCode = procCode;
    }

    public String getActCode() {
        return actCode;
    }

    public void setActCode(String actCode) {
        this.actCode = actCode;
    }

    public Object getFixml() {
        return fixml;
    }

    public void setFixml(Object fixml) {
        this.fixml = fixml;
    }
}
