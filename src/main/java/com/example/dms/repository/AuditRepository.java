package com.example.dms.repository;

import com.example.dms.model.AuditLog;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AuditRepository {

    private final Map<Long, AuditLog> storage = new HashMap<>();
    private Long currentId = 1L;

    // CREATE
    public AuditLog save(AuditLog auditLog) {
        if (auditLog.getId() == null) {
            auditLog.setId(currentId++);
        }
        storage.put(auditLog.getId(), auditLog);
        return auditLog;
    }

    // READ ALL
    public List<AuditLog> findAll() {
        return new ArrayList<>(storage.values());
    }

    // READ BY ID
    public Optional<AuditLog> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    // DELETE
    public void deleteById(Long id) {
        storage.remove(id);
    }
}