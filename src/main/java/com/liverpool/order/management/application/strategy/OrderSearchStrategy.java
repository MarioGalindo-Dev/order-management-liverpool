package com.liverpool.order.management.application.strategy;

import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.domain.model.SearchField;

public interface OrderSearchStrategy {

    SearchField field();

    boolean matches(Order order, String text);
}
