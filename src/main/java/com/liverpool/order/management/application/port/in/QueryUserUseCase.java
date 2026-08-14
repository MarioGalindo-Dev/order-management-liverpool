package com.liverpool.order.management.application.port.in;

import com.liverpool.order.management.domain.model.User;

import java.util.List;

public interface QueryUserUseCase {

    User findByUserId(String userId);

    List<User> findAll();
}
