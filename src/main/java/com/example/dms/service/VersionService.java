package com.example.dms.service;

import com.example.dms.dto.version.VersionCreateDTO;
import com.example.dms.dto.version.VersionResponseDTO;
import com.example.dms.model.*;
import com.example.dms.repository.DocumentRepository;
import com.example.dms.repository.UserRepository;
import com.example.dms.repository.VersionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VersionService {

    private final VersionRepository versionRepository;
    private final DocumentRepository documentRepository;
    private final UserRepository userRepository; // Потрібен тільки для аудиту
    private final AuditService auditService;

    public VersionService(VersionRepository versionRepository,
                          DocumentRepository documentRepository,
                          UserRepository userRepository,
                          AuditService auditService) {
        this.versionRepository = versionRepository;
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    private VersionResponseDTO mapToResponse(Version version) {
        return new VersionResponseDTO(
                version.getId(),
                version.getContent(),
                version.getVersionNumber(),
                version.getAuditLog() != null ? version.getAuditLog().getId() : null
        );
    }

    @Transactional
    public VersionResponseDTO create(VersionCreateDTO dto) {
        Document doc = documentRepository.findById(dto.getDocumentId())
                .orElseThrow(() -> new RuntimeException("Document not found"));

        User user = userRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Default User not found"));

        AuditLog auditLog = doc.getAuditLog();
        if (auditLog == null) {
            auditLog = auditService.log("Initial version created", doc, user);
            doc.setAuditLog(auditLog);
        }

        int nextNumber = (auditLog.getVersions() != null) ? auditLog.getVersions().size() + 1 : 1;

        Version version = auditService.addVersion(auditLog, dto.getContent());

        return mapToResponse(versionRepository.save(version));
    }

    public List<VersionResponseDTO> getAll() {
        return versionRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    public VersionResponseDTO getById(long id) {
        return versionRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Version not found"));
    }

    public void delete(long id) {
        versionRepository.deleteById(id);
    }
}