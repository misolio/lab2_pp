package com.example.dms.controller;

import com.example.dms.dto.version.VersionCreateDTO;
import com.example.dms.dto.version.VersionResponseDTO;
import com.example.dms.service.VersionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/versions")
public class VersionController {

    private final VersionService service;

    public VersionController(VersionService service) {
        this.service = service;
    }

    @GetMapping
    public List<VersionResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public VersionResponseDTO getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VersionResponseDTO create(@Valid @RequestBody VersionCreateDTO dto) {
        return service.create(dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}