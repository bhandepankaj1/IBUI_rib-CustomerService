package com.icici.spring.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UEDTFetchResponse {

    private List<UEDTData> data;

    public List<UEDTData> getData() {
        return data;
    }

    public void setData(List<UEDTData> data) {
        this.data = data;
    }
}
