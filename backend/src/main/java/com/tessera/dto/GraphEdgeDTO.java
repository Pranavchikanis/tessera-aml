package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GraphEdgeDTO {
    private String id;
    private String from;
    private String to;
    private String label;
    private Double value;
    private String color;
}
