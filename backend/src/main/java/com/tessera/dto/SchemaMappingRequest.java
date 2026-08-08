package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SchemaMappingRequest {
    private String batchId;
    
    // Key: Database column name (e.g. "transaction_reference")
    // Value: CSV Header name (e.g. "TxRef")
    private Map<String, String> mapping;
}
