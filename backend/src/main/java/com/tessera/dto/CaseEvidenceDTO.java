package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaseEvidenceDTO {
    private Long id;
    private String fileUrl; // For graph snapshots (Base64 or URL)
    private String description;
    
    // Tagged transaction references
    private List<String> taggedTransactionIds;
}
