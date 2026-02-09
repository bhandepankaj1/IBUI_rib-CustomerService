package com.icici.spring.model;

public class EncryptedResponseObject {

    private String encryptedKey;
    private String encryptedData;

    public EncryptedResponseObject(String encryptedKey, String encryptedData) {
        super();
        this.encryptedKey = encryptedKey;
        this.encryptedData = encryptedData;
    }

    public String getEncryptedKey() {
        return encryptedKey;
    }

    public void setEncryptedKey(String encryptedKey) {
        this.encryptedKey = encryptedKey;
    }

    public String getEncryptedData() {
        return encryptedData;
    }

    public void setEncryptedData(String encryptedData) {
        this.encryptedData = encryptedData;
    }

}