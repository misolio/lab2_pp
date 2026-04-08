package com.example.dms.controller;

import com.example.dms.model.AuditLog;
import com.example.dms.service.AuditService;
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
    public List<AuditLog> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AuditLog getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PutMapping ("/{id}")
    public  AuditLog update (@PathVariable long id, @RequestBody AuditLog updatedAudit) {
        AuditLog auditLog = service.getById(id);
        if (updatedAudit.getAction() != null) {
            auditLog.setAction(updatedAudit.getAction());
        }
        return service.update(auditLog);
    }

    @DeleteMapping ("/{id}")
    public void delete(@PathVariable long id) {
        AuditLog auditLog = service.getById(id);
        service.delete(auditLog);
    }
}