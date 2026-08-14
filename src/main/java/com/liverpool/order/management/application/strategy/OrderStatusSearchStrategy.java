package com.liverpool.order.management.application.strategy;

import com.liverpool.order.management.application.search.OrderDateParser;
import com.liverpool.order.management.domain.model.Order;
import com.liverpool.order.management.domain.model.SearchField;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class OrderStatusSearchStrategy
        implements OrderSearchStrategy {

    private final OrderDateParser dateParser;

    public OrderStatusSearchStrategy(
            OrderDateParser dateParser) {
        this.dateParser = dateParser;
    }
    @Override
    public SearchField field() {
        return SearchField.ORDER_STATUS;
    }

    @Override
    public boolean matches(Order order, String text) {
        if (order == null
                || order.getEstimatedDeliveryDate() == null) {
            return false;
        }

        return dateParser.tryParse(text)
                .map(date ->
                        date.equals(
                                order.getEstimatedDeliveryDate()
                        )
                )
                .orElse(false);
    }
}