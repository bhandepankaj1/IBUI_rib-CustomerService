package com.icici.spring.response;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Pagination {

    private String hasMoreRecords;
    private String numRecReturned;

    public String getHasMoreRecords() {
        return hasMoreRecords;
    }

    public void setHasMoreRecords(String hasMoreRecords) {
        this.hasMoreRecords = hasMoreRecords;
    }

    public String getNumRecReturned() {
        return numRecReturned;
    }

    public void setNumRecReturned(String numRecReturned) {
        this.numRecReturned = numRecReturned;
    }
}
