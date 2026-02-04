package com.icici.spring.exception;

public class AccountNotFoundException extends Exception {

    private String message;
    private String corelationId;

    public AccountNotFoundException(String message) {
        super();
        this.message = message;
    }

    public AccountNotFoundException(String message, String corelationId) {
        super();
        this.message = message;
        this.corelationId = corelationId;
    }

    private static final long serialVersionUID = 1L;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCorelationId() {
        return corelationId;
    }

    public void setCorelationId(String corelationId) {
        this.corelationId = corelationId;
    }
}
