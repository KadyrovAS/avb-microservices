package com.avb.model;

public class UserError{
    private final String code;
    private final String message;

    public UserError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
