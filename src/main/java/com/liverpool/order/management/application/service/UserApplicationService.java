package com.liverpool.order.management.application.service;

import com.liverpool.order.management.application.command.CreateUserCommand;
import com.liverpool.order.management.application.command.UpdateUserCommand;
import com.liverpool.order.management.application.port.in.CreateUserUseCase;
import com.liverpool.order.management.application.port.in.QueryUserUseCase;
import com.liverpool.order.management.application.port.in.UpdateUserUseCase;
import com.liverpool.order.management.application.port.out.UserRepositoryPort;
import com.liverpool.order.management.domain.exception.UserAlreadyExistsException;
import com.liverpool.order.management.domain.exception.UserNotFoundException;
import com.liverpool.order.management.domain.model.DeliveryAddress;
import com.liverpool.order.management.domain.model.User;

import java.util.List;

import com.liverpool.order.management.application.port.out.OrderProviderPort;
import com.liverpool.order.management.domain.model.Order;

import java.util.Objects;

public class UserApplicationService
        implements CreateUserUseCase,
        QueryUserUseCase,
        UpdateUserUseCase {

    private final UserRepositoryPort userRepository;
    private final OrderProviderPort orderProvider;

    public UserApplicationService(
            UserRepositoryPort userRepository,
            OrderProviderPort orderProvider) {

        this.userRepository = userRepository;
        this.orderProvider = orderProvider;
    }

    @Override
    public User create(CreateUserCommand command) {
        if (userRepository.existsByUserId(command.userId())) {
            throw new UserAlreadyExistsException(
                    command.userId()
            );
        }

        List<String> orderReferences =
                findOrderReferences(command.userId());

        User user = new User(
                command.userId(),
                command.name(),
                command.paternalSurname(),
                command.maternalSurname(),
                command.email(),
                orderReferences,
                new DeliveryAddress(command.deliveryAddress())

        );
        return userRepository.save(user);
    }

    @Override
    public User findByUserId(String userId) {
        User user = userRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(userId)
                );

        user.replaceOrders(findOrderReferences(userId));

        return user;
    }

    @Override
    public List<User> findAll() {
        List<Order> orders = orderProvider.findAll();
        List<User> currentUsers = userRepository.findAll();
                for(User currentUser :currentUsers){
                    currentUser.replaceOrders(
                            findOrderReferences(
                                    currentUser.getUserId(),
                                    orders
                            )
                    );
                }

        return currentUsers;
    }

    @Override
    public User update(
            String userId,
            UpdateUserCommand command) {

        User user = userRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(userId)
                );

        user.updateInformation(
                command.name(),
                command.paternalSurname(),
                command.maternalSurname(),
                command.email(),
                command.deliveryAddress()
        );

        user.replaceOrders(
                findOrderReferences(userId)
        );

        return userRepository.save(user);
    }

    private List<String> findOrderReferences(String userId) {
        return findOrderReferences(
                userId,
                orderProvider.findAll()
        );
    }

    private List<String> findOrderReferences(
            String userId,
            List<Order> orders) {

        return orders.stream()
                .filter(order ->
                                order.getUserId().equals(userId)
                )
                .map(Order::getOrderRef)
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .toList();
    }
}
