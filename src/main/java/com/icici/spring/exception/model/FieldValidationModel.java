package com.icici.spring.exception.model;

public class FieldValidationModel {

    private String message;
    private String code;
    private String error;
    private String error_description;

    public FieldValidationModel(String message, String code, String error, String error_description) {
        super();
        this.message = message;
        this.code = code;
        this.error = error;
        this.error_description = error_description;
    }

    public FieldValidationModel() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getError_description() {
        return error_description;
    }

    public void setError_description(String error_description) {
        this.error_description = error_description;
    }
}
