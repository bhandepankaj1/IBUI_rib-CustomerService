package com.icici.spring.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MiniStatementResponse {

    private AmountDetails linkedFDBalance;
    private AmountDetails chequesInClearing;
    private List<MiniStatement> miniStatementList;

    public AmountDetails getLinkedFDBalance() {
        return linkedFDBalance;
    }

    public void setLinkedFDBalance(AmountDetails linkedFDBalance) {
        this.linkedFDBalance = linkedFDBalance;
    }

    public AmountDetails getChequesInClearing() {
        return chequesInClearing;
    }

    public void setChequesInClearing(AmountDetails chequesInClearing) {
        this.chequesInClearing = chequesInClearing;
    }

    public List<MiniStatement> getMiniStatementList() {
        return miniStatementList;
    }

    public void setMiniStatementList(List<MiniStatement> miniStatementList) {
        this.miniStatementList = miniStatementList;
    }
}
