package com.icici.spring.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.icici.spring.model.MiniStatementResponse;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MiniStatementFinalResponse {

    private HeaderStatus header;
    private MiniStatementResponse data;

    public HeaderStatus getHeader() {
        return header;
    }

    public void setHeader(HeaderStatus header) {
        this.header = header;
    }

    public MiniStatementResponse getData() {
        return data;
    }

    public void setData(MiniStatementResponse data) {
        this.data = data;
    }
}
