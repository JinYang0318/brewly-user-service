package com.brewly.userservice.request;

import lombok.Builder;

@Builder
public record UsersLoginRequest(
        String email,
        String password
) {}
