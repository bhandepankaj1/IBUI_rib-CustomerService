package com.icici.spring.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.icici.spring.model.BankAccountDetailResponse;
import com.icici.spring.model.BankAccountDetailsResponse;
import com.icici.spring.model.MiniStatementResponse;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OnPageLoadResponse {

    private List<BankAccountDetailsResponse> bankAccountList;
    private BankAccountDetailResponse bankAccountDetails;
    private List<MiniStatementResponse> miniStatement;

    public List<BankAccountDetailsResponse> getBankAccountList() {
        return bankAccountList;
    }

    public void setBankAccountList(List<BankAccountDetailsResponse> bankAccountList) {
        this.bankAccountList = bankAccountList;
    }

    public BankAccountDetailResponse getBankAccountDetails() {
        return bankAccountDetails;
    }

    public void setBankAccountDetails(BankAccountDetailResponse bankAccountDetails) {
        this.bankAccountDetails = bankAccountDetails;
    }

    public List<MiniStatementResponse> getMiniStatement() {
        return miniStatement;
    }

    public void setMiniStatement(List<MiniStatementResponse> miniStatement) {
        this.miniStatement = miniStatement;
    }
}
