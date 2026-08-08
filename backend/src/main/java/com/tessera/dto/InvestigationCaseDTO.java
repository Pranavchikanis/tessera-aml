package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvestigationCaseDTO {
    private Long id;
    private String caseReference;
    private String title;
    private String status;
    private String priority;
    private String assignedUserEmail;
    private LocalDateTime sarApprovedAt;
    private Long version;
    private LocalDateTime createdAt;
    
    private List<CaseNoteDTO> notes;
    private List<CaseEvidenceDTO> evidences;
}
