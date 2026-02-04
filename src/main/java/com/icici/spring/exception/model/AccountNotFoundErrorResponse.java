package com.icici.spring.exception.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountNotFoundErrorResponse {

    private String message_type;
    private String messageCode;
    private String messageDesc;
    private String nameSpaceInfo;

    public AccountNotFoundErrorResponse() {
    }

    public AccountNotFoundErrorResponse(String message_type, String messageCode,
                                        String messageDesc, String nameSpaceInfo) {
        this.message_type = message_type;
        this.messageCode = messageCode;
        this.messageDesc = messageDesc;
        this.nameSpaceInfo = nameSpaceInfo;
    }

    public String getMessage_type() {
        return message_type;
    }

    public void setMessage_type(String message_type) {
        this.message_type = message_type;
    }

    public String getMessageCode() {
        return messageCode;
    }

    public void setMessageCode(String messageCode) {
        this.messageCode = messageCode;
    }

    public String getMessageDesc() {
        return messageDesc;
    }

    public void setMessageDesc(String messageDesc) {
        this.messageDesc = messageDesc;
    }

    public String getNameSpaceInfo() {
        return nameSpaceInfo;
    }

    public void setNameSpaceInfo(String nameSpaceInfo) {
        this.nameSpaceInfo = nameSpaceInfo;
    }
}
