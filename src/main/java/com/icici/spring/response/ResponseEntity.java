package com.icici.spring.response;

public class ResponseEntity {

    private String message;
    private int statusCode;
    private Object object;
    private boolean success;
    private String sessionId;
    private Object channelContext;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Object getChannelContext() {
        return channelContext;
    }

    public void setChannelContext(Object channelContext) {
        this.channelContext = channelContext;
    }
}
