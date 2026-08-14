package com.liverpool.order.management.infrastructure.adapter.out.mockapi.dto;

import java.util.List;

public record ExternalOrderResponse (
    String id,
    String orderRef,
    String userId,
    String canal,
    String orderStatus,
    boolean marketPlace,
    boolean giftRegistry,
    List<String> items,
    String storeName){
}
