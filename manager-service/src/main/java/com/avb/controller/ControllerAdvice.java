package com.avb.controller;

import com.avb.model.AbsenceError;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class ControllerAdvice{

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<AbsenceError> handleException(HttpClientErrorException.NotFound e) {
        AbsenceError error = new AbsenceError(e.getResponseBodyAsString());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @Data
    private static class ErrorResponse {
        private String code;
        private String message;
    }
}
