package com.liverpool.order.management.application.port.out;

import com.liverpool.order.management.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);

    Optional<User> findByUserId(String userId);

    List<User> findAll();

    boolean existsByUserId(String userId);

    void deleteByUserId(String userId);
}
