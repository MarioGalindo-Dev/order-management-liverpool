package com.liverpool.order.management.application.service;

import com.liverpool.order.management.application.port.in.QueryOrderUseCase;
import com.liverpool.order.management.application.port.out.ItemProviderPort;
import com.liverpool.order.management.application.port.out.OrderProviderPort;
import com.liverpool.order.management.application.search.OrderSearchCriteria;
import com.liverpool.order.management.application.strategy.OrderSearchStrategy;
import com.liverpool.order.management.application.strategy.OrderSearchStrategyResolver;
import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.domain.model.OrderItem;
import com.liverpool.order.management.domain.model.SearchField;
import org.jspecify.annotations.NonNull;

import java.util.*;
import java.util.stream.Collectors;

public class OrderSearchService implements QueryOrderUseCase {

    private final OrderProviderPort orderProvider;
    OrderSearchStrategyResolver strategyResolver;
    ItemProviderPort itemProvider;

    public OrderSearchService(
            OrderProviderPort orderProvider,
            ItemProviderPort itemProvider,
            OrderSearchStrategyResolver strategyResolver) {
        this.orderProvider = orderProvider;
        this.itemProvider = itemProvider;
        this.strategyResolver = strategyResolver;
    }

    private List<Order> joinOrderWithItems(
            List<Order> orders,
            Map<String, OrderItem> itemsById) {

        for (Order order : orders) {
            List<OrderItem> joinedItems =
                    new ArrayList<>(order.getItems());

            joinedItems.replaceAll(originalItem ->
                    itemsById.getOrDefault(
                            originalItem.getId(),
                            originalItem
                    )
            );

            order.setItems(joinedItems);
        }

        return orders;
    }

    @Override
    public List<Order> search(OrderSearchCriteria criteria) {
        List<Order> orders = orderProvider.findAll();
        Map<String,OrderItem> items = getItemsMap();


        List<Order> joinedOrders = joinOrderWithItems(orders, items);

        OrderSearchStrategy strategy = strategyResolver
                .resolve(criteria.getField());

        return joinedOrders.stream()
                .filter(order -> strategy.matches(order, criteria.getText()))
                .toList();
    }

    private @NonNull Map<String, OrderItem> getItemsMap() {
        return itemProvider.findAll()
                .stream()
                .collect(
                        Collectors.toMap(OrderItem::getId, orderItem -> {
                                    return orderItem;
                                }
                        )
                );
    }


}
