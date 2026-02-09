package com.icici.spring.fetchdebitcardlimit.dto;

import javax.validation.constraints.NotBlank;

public class FetchDebitCardLimitRequest {
//=====================================================
    @NotBlank(message = "userId is mandatory")
    private String userId;

    @NotBlank(message = "bankId is mandatory")
    private String bankId;

    @NotBlank(message = "accountNumber is mandatory")
    private String accountNumber;

    @NotBlank(message = "debitCardNumber is mandatory")
    private String debitCardNumber;
//=====================================================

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

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getDebitCardNumber() {
        return debitCardNumber;
    }

    public void setDebitCardNumber(String debitCardNumber) {
        this.debitCardNumber = debitCardNumber;
    }
}
