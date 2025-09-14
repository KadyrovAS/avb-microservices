package com.avb.controller;

import com.avb.model.UserException;
import com.avb.model.UserError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

@RestControllerAdvice
public class UserControllerAdvice {

    @ExceptionHandler(UserException.class)
    public ResponseEntity<UserError> handleNoSuchProductException(UserException e) {
        UserError error = new UserError(e.getCode(), e.getMessage());
        HttpStatus status = HttpStatus.valueOf(Integer.parseInt(error.getCode()));
        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public ResponseEntity<UserError> handlerHttpClientErrorException(HttpClientErrorException.NotFound e) {
        UserError error = new UserError(e.getResponseBodyAsString());
        HttpStatus status = HttpStatus.valueOf(Integer.parseInt(error.getCode()));
        return ResponseEntity.status(status).body(error);
    }

}
