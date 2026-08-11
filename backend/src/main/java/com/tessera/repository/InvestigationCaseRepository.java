package com.tessera.repository;

import com.tessera.dto.TypologyAggregationDTO;
import com.tessera.entity.InvestigationCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvestigationCaseRepository extends JpaRepository<InvestigationCase, Long> {
    Long countByStatusNot(String status);
    
    @Query(value = "SELECT CASE " +
            "WHEN title LIKE '%Fraud%' THEN 'Fraud' " +
            "WHEN title LIKE '%Laundering%' THEN 'Money Laundering' " +
            "WHEN title LIKE '%Smurf%' THEN 'Structuring/Smurfing' " +
            "ELSE 'General Suspicion' END as typology, " +
            "COUNT(*) as count FROM investigation_cases GROUP BY typology", nativeQuery = true)
    List<TypologyAggregationDTO> getCrimeTypology();

    @Query(value = "SELECT AVG(TIMESTAMPDIFF(HOUR, created_at, sar_approved_at)) FROM investigation_cases WHERE status = 'CLOSED' AND sar_approved_at IS NOT NULL", nativeQuery = true)
    Double getAverageCloseTimeHours();
}
