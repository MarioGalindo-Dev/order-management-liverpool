package com.liverpool.order.management.infrastructure.adapter.in.rest.mapper;

import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.OrderResponse;
import org.springframework.stereotype.Component;

@Component
public class OrderRestMapper {
    private final ItemRestMapper itemRestMapper;

    public OrderRestMapper(ItemRestMapper itemRestMapper) {
        this.itemRestMapper = itemRestMapper;
    }

    public  OrderResponse from(Order order){

       return new OrderResponse(order.getOrderRef(),
                order.getUserId(),
                order.getSalesChannel(),
                order.getEstimatedDeliveryDate(),
                order.isMarketplace(),
                order.isGiftRegistry(),
                order.getStoreName(),
               itemRestMapper.toResponse(order.getItems()));
    }
}
