package com.tessera.service.impl;

import com.tessera.entity.SystemAuditLog;
import com.tessera.repository.SystemAuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final SystemAuditLogRepository auditLogRepository;

    @Transactional(readOnly = true)
    public List<SystemAuditLog> getAllAuditLogs() {
        return auditLogRepository.findAllByOrderByTimestampDesc();
    }
}
