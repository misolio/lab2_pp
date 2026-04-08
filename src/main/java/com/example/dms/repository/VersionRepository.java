package com.example.dms.repository;

import com.example.dms.model.Version;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class VersionRepository {

    private final Map<Long, Version> storage = new HashMap<>();
    private Long currentId = 1L;

    public Version save(Version version) {
        if (version.getId() == null) {
            version = new Version();
        }
        storage.put(version.getId(), version);
        return version;
    }

    public List<Version> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Version> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

}