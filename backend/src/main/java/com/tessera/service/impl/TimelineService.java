package com.tessera.service.impl;

import com.tessera.dto.TimelineEventDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedList;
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
        
        LinkedList<Map<String, Object>> rollingWindow = new LinkedList<>();
        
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
                
            // Structuring logic (Rolling window)
            rollingWindow.add(row);
            
            // Remove transactions older than 48 hours from the current transaction
            while (!rollingWindow.isEmpty()) {
                Object oldestTsObj = rollingWindow.getFirst().get("tx_timestamp");
                java.time.LocalDateTime oldestTxTime = (oldestTsObj instanceof java.time.LocalDateTime) 
                    ? (java.time.LocalDateTime) oldestTsObj 
                    : ((java.sql.Timestamp) oldestTsObj).toLocalDateTime();
                    
                if (java.time.Duration.between(oldestTxTime, currentTxTime).toHours() > 48) {
                    rollingWindow.removeFirst();
                } else {
                    break; // Queue is ordered by time, so we can stop checking
                }
            }
            
            if (rollingWindow.size() >= 3) {
                double rollingSum = rollingWindow.stream()
                        .mapToDouble(r -> ((java.math.BigDecimal) r.get("amount")).doubleValue())
                        .sum();
                        
                if (rollingSum >= 45000 && rollingSum <= 50000) {
                    events.add(TimelineEventDTO.builder()
                        .id("ALERT-" + row.get("id"))
                        .title("Structuring Alert!")
                        .description("Detected " + rollingWindow.size() + " transactions summing to ₹" + rollingSum + " in rolling 48h window.")
                        .timestamp(currentTxTime)
                        .group("ALERTS")
                        .type("ALERT")
                        .build());
                    // We DO NOT clear the window. Overlapping bursts can trigger multiple alerts.
                }
            }
        }
        
        return events;
    }
}
