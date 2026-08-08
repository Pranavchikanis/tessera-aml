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
public class AddEvidenceRequest {
    private String fileUrl; // Base64 canvas string or URL
    private String description;
    private List<Long> transactionIds; // DB IDs of transactions to tag
}
