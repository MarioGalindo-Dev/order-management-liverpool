package com.liverpool.order.management.infrastructure.adapter.out.mockapi.mapper;

import com.liverpool.order.management.domain.model.OrderItem;
import com.liverpool.order.management.infrastructure.adapter.out.mockapi.dto.ExternalItemResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class OrderItemApiMapper {
    public OrderItem toDomain(ExternalItemResponse response){
      return  new OrderItem(
                response.itemId(),
                response.skuId(),
                response.quantity(),
                response.displayName(),
                response.deliveryStatus()) ;
    }

}
