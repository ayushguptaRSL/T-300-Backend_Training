package com.ayush.backendtraining.repository;

import com.ayush.backendtraining.dto.UserDTO;
import com.ayush.backendtraining.model.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

    private AtomicLong idGenerator = new AtomicLong(0);
    private Map<Long, User> users = new HashMap<>();

    public User createUser(UserDTO userDTO) {
        Long id = idGenerator.incrementAndGet();
        User user = new User(id, userDTO.getName(), userDTO.getEmail());
        users.put(id, user);
        return user;
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }
}
