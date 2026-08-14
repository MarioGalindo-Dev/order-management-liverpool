package com.liverpool.order.management.application.command;

import java.util.List;

public record UpdateUserCommand(
                                String name,
                                String paternalSurname,
                                String maternalSurname,
                                String email,
                                String deliveryAddress,
                                List<String> orders) {
}
