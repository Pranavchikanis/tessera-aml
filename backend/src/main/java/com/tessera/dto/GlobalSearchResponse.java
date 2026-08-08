package com.tessera.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class GlobalSearchResponse {
    private List<ProfileResult> profiles;
    private List<TransactionResult> transactions;
    
    @Data
    @Builder
    public static class ProfileResult {
        private Long id;
        private String name;
        private String nationalId;
        private String type; // e.g. "CustomerProfile"
    }
    
    @Data
    @Builder
    public static class TransactionResult {
        private Long id;
        private String reference;
        private String amount;
        private String type; // e.g. "TransactionLog"
    }
}
