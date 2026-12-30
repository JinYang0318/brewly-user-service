package com.brewly.userservice.util;

import com.brewly.userservice.constant.ErrorCode;
import com.brewly.userservice.exception.BadRequestException;
import com.brewly.userservice.request.UserProfileCreateRequest;

import java.util.Map;

public class ValidateUtil {
    private ValidateUtil() {
        throw new IllegalStateException("ValidateUtil class");
    }

    public static void validateUserProfileCreateRequest(
            UserProfileCreateRequest request) {

        if (request == null) {
            throw new BadRequestException(
                    ErrorCode.INVALID_REQUEST
            );
        }

        Map<String, String> requiredFields = Map.of(
                "firstName", request.getFirstName(),
                "lastName", request.getLastName(),
                "email", request.getEmail(),
                "password", request.getPassword()
        );

        requiredFields.forEach((field, value) -> {
            if (value == null || value.isBlank()) {
                throw new BadRequestException(
                        ErrorCode.REQUIRED_FIELD_MISSING,
                        field
                );
            }
        });
    }
}
