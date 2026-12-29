package com.brewly.userservice.constant;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // User
    USER_NOT_FOUND("User with ID %s not found"),
    USER_NOT_FOUND_BY_EMAIL("User not found with email: %s"),
    PREFERRED_NAME_ALREADY_EXISTS("Preferred name '%s' already exists"),
    EMAIL_ALREADY_EXISTS("Email '%s' already exists"),

    // Validation
    REQUIRED_FIELD_MISSING("Required field '%s' is missing"),
    INVALID_REQUEST("Request body cannot be null"),

    // Authorization
    ACCESS_DENIED("You do not have permission to access this resource"),

    // General
    INTERNAL_SERVER_ERROR("An unexpected error occurred");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
