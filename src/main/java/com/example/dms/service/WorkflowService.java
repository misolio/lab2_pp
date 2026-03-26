package com.example.dms.service;

import com.example.dms.model.*;
import com.example.dms.repository.AuditRepository;
import com.example.dms.repository.DocumentRepository;
import com.example.dms.repository.StatusRepository;
import com.example.dms.repository.VersionRepository;
import org.springframework.stereotype.Service;

@Service
public class WorkflowService {

    private final DocumentService documentService;
    private final AuditService auditService;
    private final AuditRepository auditRepository;
    private final DocumentRepository documentRepository;
    private final AccessControlService accessControlService;
    private final StatusRepository statusRepository;
    private final VersionRepository versionRepository;


    public WorkflowService(DocumentService documentService,
                           AuditService auditService, AuditRepository auditRepository,
                           DocumentRepository documentRepository, AccessControlService accessControlService,
                           StatusRepository statusRepository, VersionRepository versionRepository) {
        this.documentService = documentService;
        this.auditService = auditService;
        this.auditRepository = auditRepository;
        this.documentRepository = documentRepository;
        this.accessControlService = accessControlService;
        this.statusRepository = statusRepository;
        this.versionRepository = versionRepository;
    }

    public Document approveDocument(long docId, User user) {
        Document doc = documentService.getById(docId);

        doc.setStatus(new Status());

        auditService.log("Document approved", user);

        return doc;
    }
    public Document createDocument(Document document, User user) {

        accessControlService.checkCanCreate(user);

        Status draft = statusRepository.findByName("DRAFT")
                .orElseThrow(() -> new RuntimeException("Status not found"));

        document.setStatus(draft);

        Document savedDoc = documentRepository.save(document);

        AuditLog audit = new AuditLog();
        audit.setAction("CREATED");
        audit.setDocument(savedDoc);
        audit.setUser(user);

        AuditLog savedAudit = auditRepository.save(audit);

        Version version = new Version();
        version.setContent(savedDoc.getContent());
        version.setVersionNumber(1);
        version.setAuditLog(savedAudit);

        versionRepository.save(version);

        return savedDoc;
    }
}
