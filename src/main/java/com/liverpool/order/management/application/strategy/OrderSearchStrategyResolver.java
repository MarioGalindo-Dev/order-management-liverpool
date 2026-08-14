package com.liverpool.order.management.application.strategy;

import com.liverpool.order.management.domain.model.SearchField;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderSearchStrategyResolver {

    private final Map<SearchField, OrderSearchStrategy> strategies;

    public OrderSearchStrategyResolver(
            List<OrderSearchStrategy> strategies) {

        this.strategies = strategies.stream()
                .collect(Collectors.toUnmodifiableMap(
                        OrderSearchStrategy::field,
                        Function.identity()
                ));
    }

    public OrderSearchStrategy resolve(SearchField field) {
        OrderSearchStrategy strategy = strategies.get(field);

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Unsupported search field: " + field
            );
        }

        return strategy;
    }

    public Collection<OrderSearchStrategy> all() {
        return strategies.values();
    }
}