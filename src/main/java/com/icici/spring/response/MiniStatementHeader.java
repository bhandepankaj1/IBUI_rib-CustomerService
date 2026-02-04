package com.icici.spring.response;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MiniStatementHeader {

    private HeaderStatus status;

    public HeaderStatus getStatus() {
        return status;
    }

    public void setStatus(HeaderStatus status) {
        this.status = status;
    }
}
