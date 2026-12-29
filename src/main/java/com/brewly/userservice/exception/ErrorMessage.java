package com.brewly.userservice.exception;

import lombok.Builder;

@Builder
public record ErrorMessage(String message) {
}
