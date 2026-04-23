package com.example.dms.controller;

import com.example.dms.dto.audit.AuditResponseDTO;
import com.example.dms.dto.audit.AuditUpdateDTO;
import com.example.dms.service.AuditService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audits")
public class AuditController {

    private final AuditService service;

    public AuditController(AuditService service) {
        this.service = service;
    }

    @GetMapping
    public List<AuditResponseDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AuditResponseDTO getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public AuditResponseDTO update(@PathVariable long id, @RequestBody AuditUpdateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}