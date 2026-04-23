package com.example.dms.repository;

import com.example.dms.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuditRepository  extends JpaRepository<AuditLog,Long> {
    Optional<AuditLog> findByDocumentId(Long documentId);
}
