package com.liverpool.order.management.infrastructure.adapter.out.monngodb;

import com.liverpool.order.management.domain.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataUserRepository
        extends MongoRepository<UserDocument, String> {

    Optional<UserDocument> findByUserId(String userId);

    boolean existsByUserId(String userId);

    List<UserDocument> findAll();

    User save(User user);

    void deleteByUserId(String userId);
}