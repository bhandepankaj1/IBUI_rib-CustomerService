package com.icici.spring.exception.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private StatusResponse status;
    private AuthorizationModel authorization;
    private PaginationModel pagination;

    public AuthorizationModel getAuthorization() {
        return authorization;
    }

    public void setAuthorization(AuthorizationModel authorization) {
        this.authorization = authorization;
    }

    public PaginationModel getPagination() {
        return pagination;
    }

    public void setPagination(PaginationModel pagination) {
        this.pagination = pagination;
    }

    public StatusResponse getStatus() {
        return status;
    }

    public void setStatus(StatusResponse status) {
        this.status = status;
    }
}
