package com.tessera.repository;

import com.tessera.entity.SystemThreshold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemThresholdRepository extends JpaRepository<SystemThreshold, Long> {
    Optional<SystemThreshold> findByThresholdName(String thresholdName);
}
