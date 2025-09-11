package com.avb.controller;

import com.avb.model.CompanyError;
import com.avb.model.CompanyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CompanyControllerAdvice{

    @ExceptionHandler(CompanyException.class)
    public ResponseEntity<CompanyError> handleNoSuchProductException(CompanyException e) {
        CompanyError error = new CompanyError(e.getCode(), e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
