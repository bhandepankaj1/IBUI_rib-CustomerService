package com.icici.spring.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RequestStatus {

    private static final Logger log = LoggerFactory.getLogger(RequestStatus.class);

    private String codeType;
    private String cmCode;
    private String codeDescription;

    public String getCodeType() {
        return codeType;
    }

    public void setCodeType(String codeType) {
        this.codeType = codeType;
    }

    public String getCmCode() {
        return cmCode;
    }

    public void setCmCode(String cmCode) {
        this.cmCode = cmCode;
    }

    public String getCodeDescription() {
        return codeDescription;
    }

    public void setCodeDescription(String codeDescription) {
        this.codeDescription = codeDescription;
    }
}
