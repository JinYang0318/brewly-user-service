package com.brewly.userservice.response;

import lombok.Builder;

@Builder
public record SuccessResponse(
        String message
) {
}
