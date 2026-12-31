package com.brewly.userservice.dto;

import lombok.Builder;

@Builder
public record UserProfileDTO(
        Long userProfileId,
        String firstName,
        String lastName,
        String preferredName,
        String email,
        String phoneNumber,
        String address,
        String city,
        String state,
        String country,
        String postalCode,
        String role,
        String isActive
) {
}