package com.liverpool.order.management.infrastructure.adapter.out.mockapi.adapter;

import com.liverpool.order.management.application.port.out.ItemProviderPort;
import com.liverpool.order.management.domain.model.OrderItem;
import com.liverpool.order.management.infrastructure.adapter.out.mockapi.dto.ExternalItemResponse;
import com.liverpool.order.management.infrastructure.adapter.out.mockapi.mapper.OrderItemApiMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Component
public class MockApiOrderItemAdapter implements ItemProviderPort {

    private final RestClient restClient;
    private final OrderItemApiMapper mapper;

    public MockApiOrderItemAdapter( RestClient restClient, OrderItemApiMapper mapper) {
        this.restClient = restClient;
        this.mapper = mapper;
    }


    @Override
    public List<OrderItem> findAll() {

        ExternalItemResponse[] response = restClient.get()
                .uri("/items")
                .retrieve()
                .body(ExternalItemResponse[].class);

        return Arrays.stream(response)
                .map(mapper::toDomain)
                .sorted(Comparator.comparing(OrderItem::getDisplayName))
                .toList();
    }
}
