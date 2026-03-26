package com.example.dms.repository;

import com.example.dms.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditRepository  extends JpaRepository<AuditLog,Long> {
}
