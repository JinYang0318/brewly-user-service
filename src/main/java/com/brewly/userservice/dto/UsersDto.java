package com.brewly.userservice.dto;

import lombok.Builder;

@Builder
public record UsersDto(
        String email,
        String role
) { }
