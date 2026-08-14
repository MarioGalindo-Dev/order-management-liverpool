package com.liverpool.order.management.domain.model;

import java.time.LocalDate;

public class OrderItem {
    public OrderItem(String id, String skuId, int quantity, String displayName, String estimateDeliveryDate) {
        this.id = id;
        this.skuId = skuId;
        this.quantity = quantity;
        this.displayName = displayName;
        this.deliveryStatus = estimateDeliveryDate;
    }

    private String id;



    private String skuId;
    private  int quantity;

    public void setId(String id) {
        this.id = id;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    private String displayName;
    private String deliveryStatus;
    public OrderItem(String id){
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getSkuId() {
        return skuId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }
}
