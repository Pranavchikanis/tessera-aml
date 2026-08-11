package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsingErrorLogDTO {
    private Long id;
    private String batchId;
    private Integer rowNumber;
    private String errorReason;
    private String rawData;
}
