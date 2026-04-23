package com.example.dms.dto.version;

public class VersionResponseDTO {
    private Long id;
    private String content;
    private int versionNumber;
    private Long auditLogId;

    public VersionResponseDTO() {}

    public VersionResponseDTO(Long id, String content, int versionNumber, Long auditLogId) {
        this.id = id;
        this.content = content;
        this.versionNumber = versionNumber;
        this.auditLogId = auditLogId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public int getVersionNumber() { return versionNumber; }
    public void setVersionNumber(int versionNumber) { this.versionNumber = versionNumber; }
    public Long getAuditLogId() { return auditLogId; }
    public void setAuditLogId(Long auditLogId) { this.auditLogId = auditLogId; }
}