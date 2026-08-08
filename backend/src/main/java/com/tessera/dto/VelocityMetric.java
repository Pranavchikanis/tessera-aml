package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VelocityMetric {
    private String txDate;
    private Double totalAmount;
}
