package com.liverpool.order.management.application.strategy;

import com.liverpool.order.management.application.search.TextNormalizer;
import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.domain.model.SearchField;
import org.springframework.stereotype.Component;

public class OrderReferenceSearchStrategy
        implements OrderSearchStrategy {

    private final TextNormalizer normalizer;

    public OrderReferenceSearchStrategy(
            TextNormalizer normalizer) {
        this.normalizer = normalizer;
    }

    @Override
    public SearchField field() {
        return SearchField.ORDER_REF;
    }


    @Override
    public boolean matches(Order order, String text) {
        if (order.getOrderRef() == null || text == null) {
            return false;
        }
        String query = text.trim();

        if (query.isBlank() || !query.chars().allMatch(Character::isDigit)) {
            return false;
        }

        return order.getOrderRef().startsWith(query);
    }
}
