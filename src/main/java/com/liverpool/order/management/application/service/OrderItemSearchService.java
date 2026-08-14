package com.liverpool.order.management.application.service;

import com.liverpool.order.management.application.command.QueryItemCommand;
import com.liverpool.order.management.application.port.in.QueryItemUseCase;
import com.liverpool.order.management.application.port.out.ItemProviderPort;
import com.liverpool.order.management.application.search.FuzzyTextMatcher;
import com.liverpool.order.management.domain.model.OrderItem;

import java.util.List;

public class OrderItemSearchService implements QueryItemUseCase {

    private final ItemProviderPort itemProvider;
    private final FuzzyTextMatcher matcher;

    public OrderItemSearchService(ItemProviderPort itemProvider,  FuzzyTextMatcher matcher) {
        this.matcher = matcher;
        this.itemProvider = itemProvider;
    }


    @Override
    public List<OrderItem> query(QueryItemCommand   queryItemCommand) {
      List<OrderItem> itemList = itemProvider.findAll();

        return queryItemCommand.displayName().isBlank() ?
                itemList.stream().limit(10).toList() :
                itemList.stream()
               .filter(
                       orderItem ->
                               matcher.matches(orderItem.getDisplayName(),queryItemCommand.displayName()))
               .toList();
    }
}
