package com.avb.controller;

import com.avb.model.UserException;
import com.avb.model.UserError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UserControllerAdvice{

    @ExceptionHandler(UserException.class)
    public ResponseEntity<UserError> handleNoSuchProductException(UserException e) {
        UserError error = new UserError(e.getCode(), e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
