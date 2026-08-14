package com.liverpool.order.management.infrastructure.adapter.out.mockapi.dto;

public record ExternalItemResponse(
        String itemId,
        String skuId,
        Integer quantity,
        String displayName,
        String deliveryStatus,
        String id) {
}
