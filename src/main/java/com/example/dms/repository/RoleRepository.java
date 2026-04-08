package com.example.dms.repository;

import com.example.dms.model.Role;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class RoleRepository {

    private final Map<Long, Role> storage = new HashMap<>();
    private Long currentId = 1L;

    public Role save(Role role) {
        if (role.getId() == null) {
            role = new Role();
        }
        storage.put(role.getId(), role);
        return role;
    }

    public List<Role> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Role> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

}