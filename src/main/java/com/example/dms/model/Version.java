package com.example.dms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
public class Version extends BaseEntity {

    private int versionNumber;

    @NotBlank (message = "Content cannot be empty")
    @Column(length = 10000)
    private String content;

    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "audit_log_id")
    private AuditLog auditLog;

    public Version() {
        this.dateTime = LocalDateTime.now();
    }

    public Version(int versionNumber, @NotBlank String content, User user, AuditLog auditLog, Document document) {
        this.versionNumber = versionNumber;
        this.content = content;
        this.auditLog = auditLog;
        this.dateTime = LocalDateTime.now();
    }

    public int getVersionNumber() { return versionNumber; }

    public @NotBlank String getContent() { return content; }

    public LocalDateTime getDateTime() { return dateTime; }

    public AuditLog getAuditLog() { return auditLog; }

    public void setVersionNumber(int versionNumber) { this.versionNumber = versionNumber; }

    public void setContent(@NotBlank String content) { this.content = content; }

    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public void setAuditLog(AuditLog auditLog) { this.auditLog = auditLog; }

}