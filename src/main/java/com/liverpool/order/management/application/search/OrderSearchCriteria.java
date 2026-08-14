package com.liverpool.order.management.application.search;

import com.liverpool.order.management.domain.model.SearchField;

public class OrderSearchCriteria {

    private String text;

    public SearchField getField() {
        return field;
    }

    public String getText() {
        return text;
    }

    private SearchField field;
    public OrderSearchCriteria(String text, SearchField field) {
        this.text = text;
        this.field = field;
    }

}
