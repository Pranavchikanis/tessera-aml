package com.tessera.repository;

import com.tessera.entity.SystemAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemAuditLogRepository extends JpaRepository<SystemAuditLog, Long> {
    @org.springframework.data.jpa.repository.Query("SELECT a FROM SystemAuditLog a LEFT JOIN FETCH a.user ORDER BY a.timestamp DESC")
    List<SystemAuditLog> findAllByOrderByTimestampDesc();
}
