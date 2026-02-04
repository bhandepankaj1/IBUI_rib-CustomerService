package com.icici.spring.exception;

public class BankAccountSocketException extends Exception {

    private static final long serialVersionUID = 4824103218536542159L;

    private String message;

    public BankAccountSocketException(String message) {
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
