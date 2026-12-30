package com.brewly.userservice.exception;

import lombok.Builder;

@Builder
public record ErrorResponse(
        String code,
        String message
) {}
