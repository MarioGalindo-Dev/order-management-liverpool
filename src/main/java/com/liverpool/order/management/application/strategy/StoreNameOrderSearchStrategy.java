package com.liverpool.order.management.application.strategy;

import com.liverpool.order.management.application.search.FuzzyTextMatcher;
import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.domain.model.SearchField;

public class StoreNameOrderSearchStrategy
        implements OrderSearchStrategy {

    private final FuzzyTextMatcher matcher;

    public StoreNameOrderSearchStrategy(FuzzyTextMatcher matcher) {
        this.matcher = matcher;
    }

    @Override
    public SearchField field() {
        return SearchField.STORE_NAME;
    }

    @Override
    public boolean matches(Order order, String text) {
        return matcher.matches(order.getStoreName(), text);
    }
}
