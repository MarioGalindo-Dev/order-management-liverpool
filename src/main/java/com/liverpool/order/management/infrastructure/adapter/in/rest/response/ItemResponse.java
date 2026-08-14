package com.liverpool.order.management.infrastructure.adapter.in.rest.response;

public record ItemResponse(
        String id,
        String skuId,
        int quantity,
        String displayName,
        String status) {
}
