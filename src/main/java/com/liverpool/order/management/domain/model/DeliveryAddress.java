package com.liverpool.order.management.domain.model;

public class DeliveryAddress {
    String address;

    public DeliveryAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException(
                    "Delivery address cannot be blank"
            );
        }

        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}
