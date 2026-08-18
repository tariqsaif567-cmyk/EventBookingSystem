package com.Saif.EventBookingSystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EventDoesNotExistException.class)
    public ResponseEntity<ErrorResponse> handleEventDoesNotExist(
            EventDoesNotExistException exception) {

        ErrorResponse response = new
                ErrorResponse(HttpStatus.NOT_FOUND.value(), exception.getMessage());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);


    }
}