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
public class CaseNoteDTO {
    private Long id;
    private String authorEmail;
    private String noteText; // Sanitized HTML
    private LocalDateTime noteTimestamp;
}
