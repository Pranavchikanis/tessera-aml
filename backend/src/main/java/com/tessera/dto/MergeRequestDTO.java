package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MergeRequestDTO {
    private Long candidateId;
    private boolean approve;
    private String justification;
}
