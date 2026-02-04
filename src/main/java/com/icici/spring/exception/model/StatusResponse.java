package com.icici.spring.exception.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StatusResponse {

    private List<AccountNotFoundErrorResponse> message;

    public List<AccountNotFoundErrorResponse> getMessage() {
        return message;
    }

    public void setMessage(List<AccountNotFoundErrorResponse> message) {
        this.message = message;
    }
}
