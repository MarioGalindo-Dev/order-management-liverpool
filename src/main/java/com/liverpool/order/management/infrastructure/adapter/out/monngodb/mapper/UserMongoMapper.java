package com.liverpool.order.management.infrastructure.adapter.out.monngodb.mapper;

import com.liverpool.order.management.domain.model.DeliveryAddress;
import com.liverpool.order.management.domain.model.User;
import com.liverpool.order.management.infrastructure.adapter.out.monngodb.DeliveryAddressDocument;
import com.liverpool.order.management.infrastructure.adapter.out.monngodb.UserDocument;

import org.springframework.stereotype.Component;

@Component
public class UserMongoMapper {

    public UserDocument toDocument(User user) {
        UserDocument document = new UserDocument();

        document.setUserId(user.getUserId());
        document.setName(user.getName());
        document.setPaternalSurname(user.getPaternalSurname());
        document.setMaternalSurname(user.getMaternalSurname());
        document.setEmail(user.getEmail());
        document.setDeliveryAddress(
                new DeliveryAddressDocument(
                        user.getDeliveryAddress().getAddress()
                )
        );
        document.setOrders(user.getOrders());

        return document;
    }

    public User toDomain(UserDocument document) {
        return User.restore(
                document.getUserId(),
                document.getName(),
                document.getPaternalSurname(),
                document.getMaternalSurname(),
                document.getEmail(),
                new DeliveryAddress(
                        document.getDeliveryAddress().getAddress()
                ),
                document.getOrders()
        );
    }
}
