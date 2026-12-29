package com.brewly.userservice.util;

import org.mapstruct.Named;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Objects;

public final class DateTimeUtil {

    private static final ZoneId SYSTEM_ZONE =
            ZoneId.of("Asia/Kuala_Lumpur");

    private DateTimeUtil() {
        throw new IllegalStateException("Utility class");
    }

    public static OffsetDateTime getCurrentOffsetDateTime() {
        return OffsetDateTime.now(SYSTEM_ZONE);
    }

    public static OffsetDateTime getOffsetDateTime(
            LocalDateTime localDateTime) {

        if (Objects.isNull(localDateTime)) {
            return null;
        }

        return localDateTime
                .atZone(SYSTEM_ZONE)
                .toOffsetDateTime();
    }

    @Named("currentLocalDateTime")
    public static LocalDateTime getCurrentLocalDateTime() {
        return LocalDateTime.now(SYSTEM_ZONE);
    }
}