package com.tessera.service.impl;

import com.tessera.dto.DashboardMetricsResponse;
import com.tessera.dto.TypologyMetric;
import com.tessera.dto.VelocityMetric;
import com.tessera.dto.TypologyAggregationDTO;
import com.tessera.dto.VelocityAggregationDTO;
import com.tessera.repository.EntityMatchCandidateRepository;
import com.tessera.repository.InvestigationCaseRepository;
import com.tessera.repository.TransactionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final InvestigationCaseRepository caseRepository;
    private final EntityMatchCandidateRepository candidateRepository;
    private final TransactionLogRepository transactionLogRepository;

    @Transactional(readOnly = true)
    public DashboardMetricsResponse getMetrics() {
        long activeCases = caseRepository.countByStatusNot("CLOSED");
        long pendingAlerts = candidateRepository.findByStatus("PENDING").size();
        
        List<TypologyAggregationDTO> crimeTypologyProxies = caseRepository.getCrimeTypology();
        List<VelocityAggregationDTO> velocityProxies = transactionLogRepository.get7DayVelocity();

        List<TypologyMetric> crimeTypology = crimeTypologyProxies.stream()
            .map(p -> new TypologyMetric(p.getTypology(), p.getCount()))
            .collect(Collectors.toList());

        List<VelocityMetric> velocity = velocityProxies.stream()
            .map(p -> new VelocityMetric(
                p.getTxDate() != null ? p.getTxDate().toString() : null, 
                p.getTotalAmount() != null ? p.getTotalAmount().doubleValue() : 0.0))
            .collect(Collectors.toList());

        Double avgCloseTimeOpt = caseRepository.getAverageCloseTimeHours();
        long avgCloseTime = avgCloseTimeOpt != null ? Math.round(avgCloseTimeOpt) : 0L;

        return DashboardMetricsResponse.builder()
                .totalActiveCases(activeCases)
                .pendingAlerts(pendingAlerts)
                .avgCloseTimeHours(avgCloseTime)
                .crimeTypology(crimeTypology)
                .velocity7Day(velocity)
                .build();
    }
}
