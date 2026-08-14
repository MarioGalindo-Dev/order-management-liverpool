package com.liverpool.order.management.domain.model;

import java.util.List;
import java.util.Objects;

public class User {
    String userId;
    String name;
    String paternalSurname;
    String maternalSurname;
    String email;
    List<String> orders;

    public User(String userId, String name, String paternalSurname, String maternalSurname, String email, List<String> orders, DeliveryAddress deliveryAddress) {
        this.userId = userId;
        this.name = name;
        this.paternalSurname = paternalSurname;
        this.maternalSurname = maternalSurname;
        this.email = email;
        this.orders = orders;
        this.deliveryAddress = deliveryAddress;
    }





    public DeliveryAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(DeliveryAddress deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public List<String> getOrders() {
        return orders;
    }

    public void setOrders(List<String> orders) {
        this.orders = orders;
    }

    DeliveryAddress deliveryAddress;



    private void User(
            String userId,
            String name,
            String paternalSurname,
            String maternalSurname,
            String email,
            DeliveryAddress deliveryAddress,
            List<String> orders) {
        this.userId = userId;
        this.name = name;
        this.paternalSurname = paternalSurname;
        this.maternalSurname = maternalSurname;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.orders = orders;
    }

    public static User create(
            String userId,
            String name,
            String paternalSurname,
            String maternalSurname,
            String email,
            DeliveryAddress deliveryAddress) {
        return new User(
                userId,
                name,
                paternalSurname,
                maternalSurname,
                email,
                List.of(),
                deliveryAddress

        );
    }

    public static User restore(
            String userId,
            String name,
            String paternalSurname,
            String maternalSurname,
            String email,
            DeliveryAddress deliveryAddress,
            List<String> orders) {
        return new User(
                userId,
                name,
                paternalSurname,
                maternalSurname,
                email,
                orders,
                deliveryAddress

        );
    }
public boolean isNotNullAndDifferent(String obj1, String obj2){


        return (obj2 != null) && (!Objects.equals(obj1, obj2));

}
    public void updateInformation(
            String name,
            String paternalSurname,
            String maternalSurname,
            String email,
            String deliveryAddress) {
        if(isNotNullAndDifferent(this.name,name)){
            this.name = name;
        }
        if(isNotNullAndDifferent(this.paternalSurname,paternalSurname)) {
            this.paternalSurname = paternalSurname;
        }
        if(isNotNullAndDifferent(this.maternalSurname,maternalSurname)) {
            this.maternalSurname = maternalSurname;
        }
        if(isNotNullAndDifferent(this.email,email)){
            this.email = email;
        }
        if(isNotNullAndDifferent(this.deliveryAddress.address,deliveryAddress)) {
            this.deliveryAddress = new DeliveryAddress(deliveryAddress);
        }
    }
    public void replaceOrders(List<String> orders) {
        this.orders = List.copyOf(orders);
    }
    public String getPaternalSurname() {
        return paternalSurname;
    }

    public void setPaternalSurname(String paternalSurname) {
        this.paternalSurname = paternalSurname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMaternalSurname() {
        return maternalSurname;
    }

    public void setMaternalSurname(String maternalSurname) {
        this.maternalSurname = maternalSurname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
