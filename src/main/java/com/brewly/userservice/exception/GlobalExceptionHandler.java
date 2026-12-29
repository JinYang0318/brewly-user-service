package com.brewly.userservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ControllerAdvice
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFoundException(NotFoundException e) {
        log.error("NotFoundException occurred: {}", e.getMessage(), e);
        log.error("Not found: {}", e.getMessage(), e);

        return getErrorMessageRequest(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<Object> handleConflictException(ConflictException e) {
        return getErrorMessageRequest(HttpStatus.CONFLICT, e);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Object> handleBadRequestException(BadRequestException e) {
        return getErrorMessageRequest(HttpStatus.BAD_REQUEST, e);
    }

    private ResponseEntity<Object> getErrorMessageRequest(HttpStatus httpStatus, Exception e) {
        return new ResponseEntity<>(ErrorMessage.builder().message(e.getMessage()).build(), httpStatus);
    }
}
