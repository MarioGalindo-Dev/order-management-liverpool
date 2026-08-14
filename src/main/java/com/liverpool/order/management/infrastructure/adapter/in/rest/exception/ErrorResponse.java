package com.liverpool.order.management.infrastructure.adapter.in.rest.exception;

import java.time.Instant;

public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path
) {
}
