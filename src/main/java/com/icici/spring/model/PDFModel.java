package com.icici.spring.model;

public class PDFModel {

    private String fileData;
    private String fileName;
    private String contentType;
    private String channelContext;
    private String corelationId;

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getFileData() {
        return fileData;
    }

    public void setFileData(String fileData) {
        this.fileData = fileData;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getChannelContext() {
        return channelContext;
    }

    public void setChannelContext(String channelContext) {
        this.channelContext = channelContext;
    }

    public String getCorelationId() {
        return corelationId;
    }

    public void setCorelationId(String corelationId) {
        this.corelationId = corelationId;
    }
}
