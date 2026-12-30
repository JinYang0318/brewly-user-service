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
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException e) {
        log.error("NotFoundException occurred: {}", e.getMessage(), e);

        return getErrorMessageRequest(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflictException(ConflictException e) {
        log.error("ConflictException occurred: {}", e.getMessage(), e);

        return getErrorMessageRequest(HttpStatus.CONFLICT, e);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException e) {
        log.error("BadRequestException occurred: {}", e.getMessage(), e);

        return getErrorMessageRequest(HttpStatus.BAD_REQUEST, e);
    }

    private ResponseEntity<ErrorResponse> getErrorMessageRequest(
            HttpStatus httpStatus, RuntimeException e) {

        String errorCode = switch (e) {
            case NotFoundException ex -> ex.getErrorCode();
            case ConflictException ex -> ex.getErrorCode();
            case BadRequestException ex -> ex.getErrorCode();
            default -> "GEN-001";
        };

        ErrorResponse response = ErrorResponse.builder()
                .code(errorCode)
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(httpStatus).body(response);
    }
}
