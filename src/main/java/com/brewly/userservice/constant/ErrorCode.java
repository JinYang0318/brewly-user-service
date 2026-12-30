package com.brewly.userservice.constant;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // User
    USER_NOT_FOUND("USR-001", "User with ID %s not found"),
    USER_NOT_FOUND_BY_EMAIL("USR-002", "User not found with email: %s"),
    PREFERRED_NAME_ALREADY_EXISTS("USR-003", "Preferred name '%s' already exists"),
    EMAIL_ALREADY_EXISTS("USR-004", "Email '%s' already exists"),

    // Validation
    REQUIRED_FIELD_MISSING("VAL-001", "Required field '%s' is missing"),
    INVALID_REQUEST("VAL-002", "Request body cannot be null"),

    // Authorization
    ACCESS_DENIED("AUTH-001", "You do not have permission to access this resource"),
    UNAUTHORIZED("AUTH-002", "Authentication is required"),

    // General
    INTERNAL_SERVER_ERROR("GEN-001", "An unexpected error occurred");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
