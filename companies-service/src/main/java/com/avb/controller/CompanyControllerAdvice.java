package com.avb.controller;

import com.avb.model.CompanyError;
import com.avb.model.CompanyException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class CompanyControllerAdvice{
    private static final Logger logger = LoggerFactory.getLogger(CompanyControllerAdvice.class);

    @ExceptionHandler(CompanyException.class)
    public ResponseEntity<CompanyError> handleCompanyException(CompanyException e) {
        CompanyError error = new CompanyError(e.getCode(), e.getMessage());
        HttpStatus status = HttpStatus.valueOf(Integer.parseInt(error.getCode()));
        return ResponseEntity.status(status).body(error);
    }
    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<CompanyError>handlerHttpClientErrorException(HttpClientErrorException.NotFound e){
        CompanyError error = new CompanyError(e.getResponseBodyAsString());
        HttpStatus status = HttpStatus.valueOf(Integer.parseInt(error.getCode()));
        return ResponseEntity.status(status).body(error);
    }
}