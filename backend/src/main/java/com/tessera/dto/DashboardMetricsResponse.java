package com.tessera.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardMetricsResponse {
    private Long totalActiveCases;
    private Long pendingAlerts;
    private Long avgCloseTimeHours;
    private List<TypologyMetric> crimeTypology;
    private List<VelocityMetric> velocity7Day;
}
