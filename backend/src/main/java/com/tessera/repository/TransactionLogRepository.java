package com.tessera.repository;

import com.tessera.entity.TransactionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tessera.dto.VelocityAggregationDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionLogRepository extends JpaRepository<TransactionLog, Long>, JpaSpecificationExecutor<TransactionLog> {
    List<TransactionLog> findByIngestionBatchId(String batchId);
    List<TransactionLog> findByTxTimestampBetween(LocalDateTime start, LocalDateTime end);

    @Query(value = "SELECT DATE(tx_timestamp) as txDate, SUM(amount) as totalAmount FROM transaction_logs WHERE tx_timestamp >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) GROUP BY DATE(tx_timestamp) ORDER BY txDate ASC", nativeQuery = true)
    List<VelocityAggregationDTO> get7DayVelocity();

    @Query("SELECT t FROM TransactionLog t WHERE t.senderAccount.customer.id = :customerId OR t.receiverAccount.customer.id = :customerId ORDER BY t.txTimestamp DESC")
    List<TransactionLog> findByCustomerId(@org.springframework.data.repository.query.Param("customerId") Long customerId);
}
