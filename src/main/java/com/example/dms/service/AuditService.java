package com.example.dms.service;

import com.example.dms.exception.NotFoundException;
import com.example.dms.model.AuditLog;
import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.model.Version;
import com.example.dms.repository.AuditRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditService {
    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public List<AuditLog> getAll() {
        return auditRepository.findAll();
    }

    public AuditLog getById(long id) {
        return auditRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("AuditLog not found"));
    }

    public AuditLog create(AuditLog auditLog) {
        return auditRepository.save(auditLog);
    }

    public AuditLog log(String action, Document document, User user) {
        AuditLog audit = new AuditLog();
        audit.setAction(action);
        audit.setUser(user);
        audit.setDocument(document);
        audit.setTimestamp(LocalDateTime.now());

        return auditRepository.save(audit);
    }

    public Version addVersion(AuditLog auditLog, String content, User user, int versionNumber, com.example.dms.model.Document document) {
        Version version = new Version(versionNumber, content, user, auditLog, document);
        auditLog.getVersions().add(version);
        auditRepository.save(auditLog);
        return version;
    }

    public AuditLog update(AuditLog auditLog){
        return auditRepository.save(auditLog);
    }

    public  void delete (AuditLog auditLog){
        auditRepository.delete(auditLog);
    }
}