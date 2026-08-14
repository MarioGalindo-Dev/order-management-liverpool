package com.liverpool.order.management.application.port.out;

import com.liverpool.order.management.domain.model.Order;

import java.util.List;

public interface OrderProviderPort {
    public List<Order> findAll();
}
