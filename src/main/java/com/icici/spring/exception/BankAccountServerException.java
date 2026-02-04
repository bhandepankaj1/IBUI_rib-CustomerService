package com.icici.spring.exception;

public class BankAccountServerException extends Exception {

    private static final long serialVersionUID = -4751146604520611696L;

    private String corelationId;
    private Integer statusCode;

    public BankAccountServerException(String corelationId) {
        super();
        this.corelationId = corelationId;
    }

    public BankAccountServerException(String corelationId, Integer statusCode) {
        super();
        this.corelationId = corelationId;
        this.statusCode = statusCode;
    }

    public String getCorelationId() {
        return corelationId;
    }

    public void setCorelationId(String corelationId) {
        this.corelationId = corelationId;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }
}
