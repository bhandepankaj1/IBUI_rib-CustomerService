package com.icici.spring.model;

public class CsvFileResponse {

    private String base64Format;
    private String fileName;
    private String fileMimeType;

    public String getBase64Format() {
        return base64Format;
    }

    public void setBase64Format(String base64Format) {
        this.base64Format = base64Format;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileMimeType() {
        return fileMimeType;
    }

    public void setFileMimeType(String fileMimeType) {
        this.fileMimeType = fileMimeType;
    }
}
