package com.avb.controller;

import com.avb.model.AbsenceError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<AbsenceError> handleExceptionNotFound(HttpClientErrorException.NotFound e) {
        AbsenceError error = new AbsenceError(e.getResponseBodyAsString());
        HttpStatus status = HttpStatus.valueOf(Integer.parseInt(error.getCode()));
        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(HttpClientErrorException.Forbidden.class)
    public ResponseEntity<AbsenceError> handleExceptionForbidden(HttpClientErrorException.Forbidden e) {
        AbsenceError error = new AbsenceError(e.getResponseBodyAsString());
        HttpStatus status = HttpStatus.valueOf(Integer.parseInt(error.getCode()));
        return ResponseEntity.status(status).body(error);
    }

}
