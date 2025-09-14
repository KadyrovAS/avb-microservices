package com.avb.model;

public class CompanyException extends RuntimeException {
    private final String code;

    public CompanyException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
