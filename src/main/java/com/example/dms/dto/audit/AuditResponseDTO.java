package com.example.dms.dto.audit;

import com.example.dms.dto.version.VersionShortDTO;

import java.time.LocalDateTime;
import java.util.List;

public class AuditResponseDTO {
    private final List<Long> versionIds;
    private Long id;
    private String action;
    private LocalDateTime timestamp;
    private String userName;
    private List<VersionShortDTO> versions;
    public AuditResponseDTO(Long id, String action, LocalDateTime timestamp, String userName, List<Long> versionIds) {
        this.id = id;
        this.action = action;
        this.timestamp = timestamp;
        this.userName = userName;
        this.versionIds = versionIds;
    }
    
    public Long getId() { return id; }
    public String getAction() { return action; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getUserName() { return userName; }
    public List<Long> getVersionIds() { return versionIds; }
}