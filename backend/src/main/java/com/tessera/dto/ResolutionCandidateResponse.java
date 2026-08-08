package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResolutionCandidateResponse {
    private Long candidateId;
    
    private Long sourceProfileId;
    private String sourceName;
    private String sourcePhone;
    private String sourceAddress;
    
    private Long targetProfileId;
    private String targetName;
    private String targetPhone;
    private String targetAddress;
    
    private Integer matchScore;
}
