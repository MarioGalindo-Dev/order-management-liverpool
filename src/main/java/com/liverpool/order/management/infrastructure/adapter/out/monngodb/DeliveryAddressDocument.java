package com.liverpool.order.management.infrastructure.adapter.out.monngodb;

import lombok.Data;

@Data
public class DeliveryAddressDocument {
    String address;

    public DeliveryAddressDocument(String address) {
        this.address = address;
    }
}
