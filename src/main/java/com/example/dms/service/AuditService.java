package com.example.dms.service;

import com.example.dms.dto.audit.AuditResponseDTO;
import com.example.dms.dto.audit.AuditUpdateDTO;
import com.example.dms.dto.document.DocumentResponseDTO;
import com.example.dms.model.AuditLog;
import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.model.Version;
import com.example.dms.repository.AuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuditService {
    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    private AuditResponseDTO mapToResponse(AuditLog audit) {
        List<Long> versionIds = (audit.getVersions() != null)
                ? audit.getVersions().stream().map(Version::getId).toList()
                : new ArrayList<>();

        return new AuditResponseDTO(
                audit.getId(),
                audit.getAction(),
                audit.getTimestamp(),
                audit.getUser() != null ? audit.getUser().getName() : "Unknown",
                versionIds
        );
    }

    public List<AuditResponseDTO> getAll() {
        return auditRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public AuditResponseDTO getById(long id) {
        AuditLog audit = auditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AuditLog not found"));
        return mapToResponse(audit);
    }

    @Transactional
    public AuditLog log(String action, Document document, User user) {
        AuditLog audit = new AuditLog();
        audit.setAction(action);
        audit.setUser(user);
        audit.setDocument(document);
        audit.setTimestamp(LocalDateTime.now());
        return auditRepository.save(audit);
    }

    @Transactional
    public Version addVersion(AuditLog auditLog, String content) {
        Version version = new Version();
        version.setContent(content);
        version.setDateTime(LocalDateTime.now()); // Це поле у тебе є
        version.setAuditLog(auditLog);
        version.setVersionNumber(0);

        if (auditLog.getVersions() == null) {
            auditLog.setVersions(new ArrayList<>());
        }
        auditLog.getVersions().add(version);

        auditRepository.save(auditLog);
        return version;
    }
    @Transactional
    public AuditResponseDTO update(long id, AuditUpdateDTO dto) {
        AuditLog audit = auditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AuditLog not found"));

        if (dto.getAction() != null) {
            audit.setAction(dto.getAction());
        }

        return mapToResponse(auditRepository.save(audit));
    }

    public void delete(long id) {
        auditRepository.deleteById(id);
    }

}