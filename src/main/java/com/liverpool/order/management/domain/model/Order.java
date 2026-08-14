package com.liverpool.order.management.domain.model;

import java.time.LocalDate;
import java.util.List;

public class Order {
    public String getOrderRef() {
        return orderRef;
    }

    private final String orderRef;
   private final String userId;
   private final SalesChannel salesChannel;
   private final LocalDate estimatedDeliveryDate;
   private final boolean marketplace;
   private final boolean giftRegistry;



    private final String storeName;
   private List<OrderItem> items;

    public String getUserId() {
        return userId;
    }

    public SalesChannel getSalesChannel() {
        return salesChannel;
    }

    public LocalDate getEstimatedDeliveryDate() {
        return estimatedDeliveryDate;
    }

    public boolean isMarketplace() {
        return marketplace;
    }

    public boolean isGiftRegistry() {
        return giftRegistry;
    }

    public String getStoreName() {
        return storeName;
    }


    public List<OrderItem> getItems() {
        return items;
    }
    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Order(String orderRef, String userId, SalesChannel salesChannel, LocalDate estimatedDeliveryDate, boolean marketplace, boolean giftRegistry, String storeName, List<String> itemIds) {
        this.orderRef = orderRef;
        this.userId = userId;
        this.salesChannel = salesChannel;
        this.estimatedDeliveryDate = estimatedDeliveryDate;
        this.marketplace = marketplace;
        this.giftRegistry = giftRegistry;
        this.storeName = storeName;
        this.items = itemIds.stream().map(OrderItem::new).toList();
    }
}
 /*{
         "orderRef": "20251208711600070401",
         "userId": "93a5c099-3bbe-4718-8a0a-2e1bae0e08c8",
         "canal": "physical",
         "orderStatus": "2025-11-10",
         "marketPlace": true,
         "giftRegistry": false,
         "items": [
         "20251208711600070401-1179251813",
         "20251208711600070401-1150792602"
         ],
         "storeName": "Liverpool Angelópolis",
         "id": "4"
         },
         {*/