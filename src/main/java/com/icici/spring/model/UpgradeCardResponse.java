package com.icici.spring.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpgradeCardResponse {

    private static final Logger log = LoggerFactory.getLogger(UpgradeCardResponse.class);

    private String requestRefNo;
    private String respMessage;
    private String resCode;
    private String userField37;
    private String userField38;
    private String dummyField3;
    private String minorAct;
    private String typeOfAddress;
    private String classification1;
    private String classification2;
    private String mandUserField3;
    private String iboxCity;
    private String iboxState;
    private String iboxTerminal;
    private String iboxTerminalAddress;

    public UpgradeCardResponse() {}

    public UpgradeCardResponse(String requestRefNo, String resCode, String userField37,
                              String userField38, String dummyField3) {
        this.requestRefNo = requestRefNo;
        this.resCode = resCode;
        this.userField37 = userField37;
        this.userField38 = userField38;
        this.dummyField3 = dummyField3;
    }

    public String getRequestRefNo() { return requestRefNo; }
    public void setRequestRefNo(String requestRefNo) { this.requestRefNo = requestRefNo; }

    public String getRespMessage() { return respMessage; }
    public void setRespMessage(String respMessage) { this.respMessage = respMessage; }

    public String getResCode() { return resCode; }
    public void setResCode(String resCode) { this.resCode = resCode; }

    public String getUserField37() { return userField37; }
    public void setUserField37(String userField37) { this.userField37 = userField37; }

    public String getUserField38() { return userField38; }
    public void setUserField38(String userField38) { this.userField38 = userField38; }

    public String getDummyField3() { return dummyField3; }
    public void setDummyField3(String dummyField3) { this.dummyField3 = dummyField3; }

    public String getMinorAct() { return minorAct; }
    public void setMinorAct(String minorAct) { this.minorAct = minorAct; }

    public String getTypeOfAddress() { return typeOfAddress; }
    public void setTypeOfAddress(String typeOfAddress) { this.typeOfAddress = typeOfAddress; }

    public String getClassification1() { return classification1; }
    public void setClassification1(String classification1) { this.classification1 = classification1; }

    public String getClassification2() { return classification2; }
    public void setClassification2(String classification2) { this.classification2 = classification2; }

    public String getMandUserField3() { return mandUserField3; }
    public void setMandUserField3(String mandUserField3) { this.mandUserField3 = mandUserField3; }

    public String getIboxCity() { return iboxCity; }
    public void setIboxCity(String iboxCity) { this.iboxCity = iboxCity; }

    public String getIboxState() { return iboxState; }
    public void setIboxState(String iboxState) { this.iboxState = iboxState; }

    public String getIboxTerminal() { return iboxTerminal; }
    public void setIboxTerminal(String iboxTerminal) { this.iboxTerminal = iboxTerminal; }

    public String getIboxTerminalAddress() { return iboxTerminalAddress; }
    public void setIboxTerminalAddress(String iboxTerminalAddress) { this.iboxTerminalAddress = iboxTerminalAddress; }

    @Override
    public String toString() {
        return "UpgradeCardResponse{" +
                "requestRefNo='" + requestRefNo + '\'' +
                ", respMessage='" + respMessage + '\'' +
                ", resCode='" + resCode + '\'' +
                '}';
    }
}
