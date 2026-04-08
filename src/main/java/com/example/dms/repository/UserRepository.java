package com.example.dms.repository;

import com.example.dms.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepository {

    private final Map<Long, User> storage = new HashMap<>();
    private Long currentId = 1L;

    public User save(User user) {
        if (user.getId() == null) {
            user = new User();
        }
        storage.put(user.getId(), user);
        return user;
    }

    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }
}