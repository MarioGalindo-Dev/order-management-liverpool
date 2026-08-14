package com.liverpool.order.management.infrastructure.adapter.in.rest.mapper;

import com.liverpool.order.management.application.command.QueryItemCommand;
import com.liverpool.order.management.domain.model.OrderItem;
import com.liverpool.order.management.infrastructure.adapter.in.rest.request.QueryItemRequest;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.ItemResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ItemRestMapper {

    public List<ItemResponse> toResponse(List<OrderItem> orderItem){

         return orderItem.stream().map( currentItem ->new ItemResponse(currentItem.getId(),
                    currentItem.getSkuId(),
                    currentItem.getQuantity(),
                    currentItem.getDisplayName(),
                    currentItem.getDeliveryStatus())).toList();

    }
    public QueryItemCommand toDomain(QueryItemRequest queryItemRequest){

        return new QueryItemCommand(queryItemRequest.displayName());
    }
}
