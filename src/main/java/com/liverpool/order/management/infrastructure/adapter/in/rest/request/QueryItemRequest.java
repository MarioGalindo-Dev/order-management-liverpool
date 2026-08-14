package com.liverpool.order.management.infrastructure.adapter.in.rest.request;

import jakarta.validation.constraints.NotBlank;

public record QueryItemRequest(@NotBlank String displayName) {
}
