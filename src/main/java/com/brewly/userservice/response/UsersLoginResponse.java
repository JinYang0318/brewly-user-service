package com.brewly.userservice.response;

import lombok.Builder;

@Builder
public record UsersLoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn) {
}
