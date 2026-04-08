package com.example.dms.service;

import com.example.dms.exception.NotFoundException;
import com.example.dms.model.AuditLog;
import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.model.Version;
import com.example.dms.repository.VersionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VersionService {

    private final VersionRepository versionRepository;
    private final AuditService auditService;

    public VersionService(VersionRepository versionRepository, AuditService auditService) {
        this.versionRepository = versionRepository;
        this.auditService = auditService;
    }


    public List<Version> getAll() {
        return versionRepository.findAll();
    }

    public Version getById(long id) {
        return versionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Version not found"));
    }

    public Version createVersion(Document doc, String content, User user) {
        AuditLog auditLog = doc.getAuditLog();
        if (auditLog == null) {
            auditLog = auditService.log("Initial version created", doc, user);
            doc.setAuditLog(auditLog);
        }

        int versionNumber = auditLog.getVersions().size() + 1;

        Version version = auditService.addVersion(auditLog, content, user, versionNumber, doc);

        versionRepository.save(version);

        return version;
    }
    public void delete(Version version) {
        versionRepository.delete(version);
    }
}