package com.tessera.service.impl;

import com.tessera.dto.TimelineEventDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TimelineService {

    private final JdbcTemplate jdbcTemplate;

    @Transactional(readOnly = true)
    public List<TimelineEventDTO> getTimelineEvents(Long customerId) {
        String sql = "SELECT t.id, t.amount, t.tx_timestamp, t.transaction_reference, " +
                     "s.account_number as sender_acc, r.account_number as receiver_acc " +
                     "FROM transaction_logs t " +
                     "JOIN bank_accounts s ON t.sender_account_id = s.id " +
                     "JOIN bank_accounts r ON t.receiver_account_id = r.id " +
                     "WHERE s.customer_id = ? OR r.customer_id = ? " +
                     "ORDER BY t.tx_timestamp ASC LIMIT 500";
                     
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, customerId, customerId);
        List<TimelineEventDTO> events = new ArrayList<>();
        
        java.time.LocalDateTime windowStart = null;
        double rollingSum = 0;
        int transactionCount = 0;
        
        for (Map<String, Object> row : rows) {
            Object tsObj = row.get("tx_timestamp");
            java.time.LocalDateTime currentTxTime;
            if (tsObj instanceof java.time.LocalDateTime) {
                currentTxTime = (java.time.LocalDateTime) tsObj;
            } else {
                currentTxTime = ((java.sql.Timestamp) tsObj).toLocalDateTime();
            }
            java.math.BigDecimal amount = (java.math.BigDecimal) row.get("amount");
            events.add(TimelineEventDTO.builder()
                .id("TX-" + row.get("id"))
                .title("Transaction: ₹" + amount)
                .description(row.get("sender_acc") + " -> " + row.get("receiver_acc"))
                .timestamp(currentTxTime)
                .group("TRANSACTIONS")
                .type("TRANSACTION")
                .build());
                
            // Check for structuring logic
            if (windowStart == null || java.time.Duration.between(windowStart, currentTxTime).toHours() > 48) {
                windowStart = currentTxTime;
                rollingSum = amount.doubleValue();
                transactionCount = 1;
            } else {
                rollingSum += amount.doubleValue();
                transactionCount++;
            }
            
            if (transactionCount >= 3 && rollingSum >= 45000 && rollingSum <= 50000) {
                events.add(TimelineEventDTO.builder()
                    .id("ALERT-" + row.get("id"))
                    .title("Structuring Alert!")
                    .description("Detected " + transactionCount + " transactions summing to ₹" + rollingSum + " in 48h.")
                    .timestamp(currentTxTime)
                    .group("ALERTS")
                    .type("ALERT")
                    .build());
                windowStart = null; // reset
                rollingSum = 0;
                transactionCount = 0;
            }
        }
        
        return events;
    }
}
