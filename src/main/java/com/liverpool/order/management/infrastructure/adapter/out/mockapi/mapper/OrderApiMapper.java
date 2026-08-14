package com.liverpool.order.management.infrastructure.adapter.out.mockapi.mapper;

import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.domain.model.SalesChannel;
import com.liverpool.order.management.infrastructure.adapter.out.mockapi.dto.ExternalOrderResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class OrderApiMapper {
    public Order toDomain(ExternalOrderResponse response){


        return new Order(
                response.orderRef(),
                response.userId(),
                SalesChannel.from(response.canal()),
                LocalDate.parse(response.orderStatus()),
                response.marketPlace(),
                response.giftRegistry(),
                response.storeName(),
                response.items()
        );
    }

}
