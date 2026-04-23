package com.example.dms.service;

import com.example.dms.dto.document.DocumentResponseDTO;
import com.example.dms.model.*;
import com.example.dms.repository.DocumentRepository;
import com.example.dms.repository.StatusRepository;
import com.example.dms.repository.AuditRepository; // Додано
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class WorkflowService {

    private final AuditService auditService;
    private final DocumentRepository documentRepository;
    private final AccessControlService accessControlService;
    private final StatusRepository statusRepository;
    private final AuditRepository auditRepository;

    public WorkflowService(AuditService auditService,
                           DocumentRepository documentRepository,
                           AccessControlService accessControlService,
                           StatusRepository statusRepository,
                           AuditRepository auditRepository) {
        this.auditService = auditService;
        this.documentRepository = documentRepository;
        this.accessControlService = accessControlService;
        this.statusRepository = statusRepository;
        this.auditRepository = auditRepository;
    }

    private DocumentResponseDTO mapToResponse(Document doc) {
        String statusName = (doc.getStatus() != null) ? doc.getStatus().getName() : "No Status";
        return new DocumentResponseDTO(
                doc.getId(),
                doc.getTitle(),
                doc.getContent(),
                statusName,
                doc.getCreatedAt()
        );
    }

    @Transactional
    public DocumentResponseDTO approveDocument(long docId, User user) {
        Document doc = documentRepository.findById(docId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        Status approved = statusRepository.findByName("APPROVED")
                .orElseGet(() -> {
                    Status newStatus = new Status();
                    newStatus.setName("APPROVED");
                    return statusRepository.save(newStatus);
                });

        doc.setStatus(approved);
        Document savedDoc = documentRepository.save(doc);

        // Перевіряємо наявність аудиту, щоб не було дублікатів (як у update)
        AuditLog audit = savedDoc.getAuditLog();
        if (audit == null) {
            audit = auditService.log("DOCUMENT_APPROVED", savedDoc, user);
        } else {
            audit.setAction("DOCUMENT_APPROVED");
            audit.setTimestamp(LocalDateTime.now());
            auditRepository.save(audit);
        }

        auditService.addVersion(audit, savedDoc.getContent());

        return mapToResponse(savedDoc);
    }

    @Transactional
    public DocumentResponseDTO createDocument(Document document, User user) {
        accessControlService.checkCanCreate(user);

        Status draft = statusRepository.findByName("DRAFT")
                .orElseGet(() -> {
                    Status newStatus = new Status();
                    newStatus.setName("DRAFT");
                    return statusRepository.save(newStatus);
                });

        document.setStatus(draft);
        Document savedDoc = documentRepository.save(document);

        AuditLog audit = auditService.log("CREATED", savedDoc, user);

        auditService.addVersion(audit, savedDoc.getContent());

        return mapToResponse(savedDoc);
    }

    @Transactional
    public DocumentResponseDTO updateDocument(long docId, String newContent, User user) {
        Document doc = documentRepository.findById(docId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        doc.setContent(newContent);
        Document savedDoc = documentRepository.save(doc);

        AuditLog audit = auditRepository.findByDocumentId(docId)
                .map(existingAudit -> {
                    existingAudit.setTimestamp(LocalDateTime.now());
                    existingAudit.setAction("DOCUMENT_UPDATED");
                    return auditRepository.save(existingAudit);
                })
                .orElseGet(() -> auditService.log("DOCUMENT_UPDATED", savedDoc, user));

        auditService.addVersion(audit, newContent);

        return mapToResponse(savedDoc);
    }
}