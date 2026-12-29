package com.brewly.userservice.dto;

import lombok.Builder;

import java.time.OffsetDateTime;

@Builder
public record BaseAuditDTO(
        OffsetDateTime createdDate,
        String createdBy,
        OffsetDateTime updatedDate,
        String updatedBy
) {
}
