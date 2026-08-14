package com.liverpool.order.management.infrastructure.adapter.in.rest.response;

import com.liverpool.order.management.domain.model.SalesChannel;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
    String orderRef,
    String userId,
    SalesChannel salesChannel,
    LocalDate estimatedDeliveryDate,
    boolean marketplace,
    boolean giftRegistry,
    String storeName,
    List<ItemResponse> items){




}
