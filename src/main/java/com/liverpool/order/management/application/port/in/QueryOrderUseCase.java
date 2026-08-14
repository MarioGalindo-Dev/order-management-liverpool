package com.liverpool.order.management.application.port.in;

import com.liverpool.order.management.application.search.OrderSearchCriteria;
import com.liverpool.order.management.domain.model.Order;

import java.util.List;

public interface QueryOrderUseCase {

    public List<Order> search(OrderSearchCriteria criteria);
}
