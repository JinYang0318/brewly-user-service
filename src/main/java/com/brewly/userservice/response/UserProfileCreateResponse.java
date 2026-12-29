package com.brewly.userservice.response;

import lombok.Builder;

@Builder
public record UserProfileCreateResponse(
        Long userId,
        Long userProfileId,
        String email,
        String role
) {}