package com.Saif.EventBookingSystem.exception;

import com.Saif.EventBookingSystem.dto.ErrorResponseDto;
import com.Saif.EventBookingSystem.dto.InvalidArgumentDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EventDoesNotExistException.class)
    public ResponseEntity<ErrorResponseDto> handleEventDoesNotExist(
            EventDoesNotExistException exception, HttpServletRequest servletRequest) {

        ErrorResponseDto response = new
                ErrorResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                exception.getMessage(),
                servletRequest.getRequestURI());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<InvalidArgumentDto> handleEventDoesNotExist(
            MethodArgumentNotValidException exception, HttpServletRequest servletRequest) {

        Map<String,String> allErrors = new HashMap<>();

        exception.getFieldErrors().
                stream().
                forEach(error -> allErrors.put(error.getField(), error.getDefaultMessage()));

        InvalidArgumentDto response = new
                InvalidArgumentDto(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Error in Validation",
                servletRequest.getRequestURI(),
                allErrors
                );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

    }


}