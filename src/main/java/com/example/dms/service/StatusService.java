package com.example.dms.service;

import com.example.dms.model.Status;
import com.example.dms.repository.StatusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatusService {
    private final StatusRepository statusRepository;

    public StatusService(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }


    public List<Status> getAll() {
        return statusRepository.findAll();
    }

    public Status getById(long id) {
        return statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Status not found"));
    }

    public Status create(Status status) {
        return statusRepository.save(status);
    }
}
