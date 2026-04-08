package com.example.dms.repository;

import com.example.dms.model.Status;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StatusRepository {

    private final Map<Long, Status> storage = new HashMap<>();
    private Long currentId = 1L;

    public Status save(Status status) {
        if (status.getId() == null) {
            status = new Status();
        }
        storage.put(status.getId(), status);
        return status;
    }

    public List<Status> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Status> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

}