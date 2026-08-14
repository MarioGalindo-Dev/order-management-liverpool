package com.liverpool.order.management.application.port.out;

import com.liverpool.order.management.domain.model.OrderItem;

import java.util.List;

public interface ItemProviderPort {

    public List<OrderItem> findAll() ;
}

