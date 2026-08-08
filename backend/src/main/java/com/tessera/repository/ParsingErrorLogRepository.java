package com.tessera.repository;

import com.tessera.entity.ParsingErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParsingErrorLogRepository extends JpaRepository<ParsingErrorLog, Long> {
    List<ParsingErrorLog> findByBatchId(String batchId);
}
