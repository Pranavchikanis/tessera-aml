package com.tessera.controller;

import com.tessera.entity.SystemAuditLog;
import com.tessera.service.impl.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditLogService auditLogService;

    @GetMapping("/logs")
    @PreAuthorize("hasAnyRole('ADMIN', 'AUDITOR', 'SUPERVISOR')")
    public ResponseEntity<List<java.util.Map<String, Object>>> getAuditLogs() {
        List<SystemAuditLog> logs = auditLogService.getAllAuditLogs();
        List<java.util.Map<String, Object>> response = logs.stream().map(log -> {
            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("id", log.getId());
            map.put("timestamp", log.getTimestamp());
            map.put("actionType", log.getActionType());
            map.put("targetEntityType", log.getTargetEntityType());
            map.put("targetRecordId", log.getTargetRecordId());
            map.put("payloadBefore", log.getPayloadBefore());
            map.put("payloadAfter", log.getPayloadAfter());
            
            // Extract user email safely
            if (log.getUser() != null) {
                map.put("userEmail", log.getUser().getEmail());
            } else {
                map.put("userEmail", "System");
            }
            return map;
        }).collect(java.util.stream.Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
}
