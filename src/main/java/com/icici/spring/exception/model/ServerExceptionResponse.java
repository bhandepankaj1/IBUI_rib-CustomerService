package com.icici.spring.exception.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServerExceptionResponse {

    private String message;
    private String localisedMessage;
    private String cause;
    private Integer statusCode;

    public ServerExceptionResponse(String message, String localisedMessage, Integer statusCode) {
        super();
        this.message = message;
        this.localisedMessage = localisedMessage;
        this.statusCode = statusCode;
    }

    public ServerExceptionResponse(String message, String localisedMessage,
                                   String cause, Integer statusCode) {
        super();
        this.message = message;
        this.localisedMessage = localisedMessage;
        this.cause = cause;
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLocalisedMessage() {
        return localisedMessage;
    }

    public void setLocalisedMessage(String localisedMessage) {
        this.localisedMessage = localisedMessage;
    }

    public String getCause() {
        return cause;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }
}
