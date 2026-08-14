package com.liverpool.order.management.application.port.in;

import com.liverpool.order.management.application.command.QueryItemCommand;
import com.liverpool.order.management.domain.model.OrderItem;

import java.util.List;
import java.util.Map;

public interface QueryItemUseCase {

    public List<OrderItem> query(QueryItemCommand displayName);
}
