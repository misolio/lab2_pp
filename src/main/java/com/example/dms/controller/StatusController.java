package com.example.dms.controller;


import com.example.dms.dto.status.StatusCreateDTO;
import com.example.dms.dto.status.StatusUpdateDTO;
import com.example.dms.model.Status;
import com.example.dms.service.StatusService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/statuses")
public class StatusController {

    private final StatusService service;

    public StatusController(StatusService service) {
        this.service = service;
    }

    @GetMapping
    public List<Status> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Status getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Status> create(@Valid @RequestBody StatusCreateDTO dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }

}
