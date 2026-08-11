package com.tessera.service.impl;

import com.tessera.dto.TimelineEventDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TimelineServiceTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private TimelineService timelineService;

    @Test
    void testRollingWindowStructuringDetection() {
        LocalDateTime baseTime = LocalDateTime.of(2026, 8, 1, 10, 0);

        List<Map<String, Object>> mockRows = List.of(
                Map.of("id", 1L, "amount", new BigDecimal("10000"), "tx_timestamp", Timestamp.valueOf(baseTime), "sender_acc", "123", "receiver_acc", "456"),
                Map.of("id", 2L, "amount", new BigDecimal("15000"), "tx_timestamp", Timestamp.valueOf(baseTime.plusHours(10)), "sender_acc", "123", "receiver_acc", "456"),
                Map.of("id", 3L, "amount", new BigDecimal("20000"), "tx_timestamp", Timestamp.valueOf(baseTime.plusHours(20)), "sender_acc", "123", "receiver_acc", "456"),
                Map.of("id", 4L, "amount", new BigDecimal("10000"), "tx_timestamp", Timestamp.valueOf(baseTime.plusHours(30)), "sender_acc", "123", "receiver_acc", "456")
        );

        when(jdbcTemplate.queryForList(anyString(), anyLong(), anyLong())).thenReturn(mockRows);

        List<TimelineEventDTO> events = timelineService.getTimelineEvents(1L);

        // 4 transactions
        // Rolling window evaluation:
        // TX1 (10,000)
        // TX2 (15,000)
        // TX3 (20,000) -> Sum 45,000. Alert!
        // TX4 (10,000) -> Sum 55,000. No alert. wait, no! TX1 + TX2 + TX3 + TX4 = 55000 (no alert).
        // Let's count alerts
        long alertCount = events.stream().filter(e -> "ALERT".equals(e.getType())).count();
        assertEquals(1, alertCount);
    }
}
