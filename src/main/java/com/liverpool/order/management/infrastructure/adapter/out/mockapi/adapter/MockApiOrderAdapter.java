package com.liverpool.order.management.infrastructure.adapter.out.mockapi.adapter;

import com.liverpool.order.management.application.port.out.OrderProviderPort;
import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.infrastructure.adapter.out.mockapi.dto.ExternalOrderResponse;
import com.liverpool.order.management.infrastructure.adapter.out.mockapi.mapper.OrderApiMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Component
public class MockApiOrderAdapter implements OrderProviderPort {

    private final RestClient restClient;
    private final OrderApiMapper mapper;

    public MockApiOrderAdapter(RestClient restClient, OrderApiMapper mapper) {
        this.restClient = restClient;
        this.mapper = mapper;
    }


    @Override
    public List<Order> findAll() {
        ExternalOrderResponse[] response = restClient.get()
                .uri("/pedidos")
                .retrieve()
                .body(ExternalOrderResponse[].class);

        return Arrays.stream(response)
                .map(mapper::toDomain)
                .toList();
    }
}
