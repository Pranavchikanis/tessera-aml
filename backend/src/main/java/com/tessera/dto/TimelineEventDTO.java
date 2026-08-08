package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimelineEventDTO {
    private String id;
    private String title;
    private String description;
    private LocalDateTime timestamp;
    private String group;
    private String type; // ALERT, TRANSACTION
}
