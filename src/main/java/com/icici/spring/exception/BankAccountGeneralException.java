package com.icici.spring.exception;

public class BankAccountGeneralException extends Exception {

    private static final long serialVersionUID = 1898623827268801710L;

    private String message;

    public BankAccountGeneralException(String message) {
        super();
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
