package com.icici.spring.exception.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaginationModel {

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
