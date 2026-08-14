package com.liverpool.order.management.application.command;


public record CreateUserCommand(
        String userId,
        String name,
        String paternalSurname,
        String maternalSurname,
        String email,
        String deliveryAddress
) {
}
