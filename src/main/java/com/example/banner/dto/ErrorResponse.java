package com.example.banner.dto;

import java.time.Instant;

/**
 * Standard error payload returned for invalid banner requests.
 */
public record ErrorResponse(
        int status,
        String error,
        String message,
        Instant timestamp
) {
}
