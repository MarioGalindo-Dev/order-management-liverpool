package com.liverpool.order.management.infrastructure.adapter.out.monngodb.adapter;

import com.liverpool.order.management.application.port.out.UserRepositoryPort;
import com.liverpool.order.management.domain.model.User;
import com.liverpool.order.management.infrastructure.adapter.out.monngodb.SpringDataUserRepository;
import com.liverpool.order.management.infrastructure.adapter.out.monngodb.UserDocument;
import com.liverpool.order.management.infrastructure.adapter.out.monngodb.mapper.UserMongoMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserMongoAdapter implements UserRepositoryPort {

    private final SpringDataUserRepository mongoRepository;
    private final UserMongoMapper mapper;

    public UserMongoAdapter(
            SpringDataUserRepository mongoRepository,
            UserMongoMapper mapper) {
        this.mongoRepository = mongoRepository;
        this.mapper = mapper;
    }

    @Override
    public User save(User user) {
        UserDocument document = mapper.toDocument(user);
        UserDocument saved = mongoRepository.save(document);

        return mapper.toDomain(saved);
    }

    @Override
    public Optional<User> findByUserId(String userId) {
        return mongoRepository.findByUserId(userId)
                .map(mapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return mongoRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByUserId(String userId) {
        return mongoRepository.existsByUserId(userId);
    }

    @Override
    public void deleteByUserId(String userId) {
        mongoRepository.deleteByUserId(userId);
    }
}
