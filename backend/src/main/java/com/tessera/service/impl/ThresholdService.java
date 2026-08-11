package com.tessera.service.impl;

import com.tessera.entity.SystemThreshold;
import com.tessera.repository.SystemThresholdRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ThresholdService {

    private final SystemThresholdRepository thresholdRepository;

    public BigDecimal getThreshold(String name, BigDecimal defaultValue) {
        return thresholdRepository.findByThresholdName(name)
                .map(SystemThreshold::getThresholdValue)
                .orElse(defaultValue);
    }

    @Transactional(readOnly = true)
    public List<SystemThreshold> getAllThresholds() {
        return thresholdRepository.findAll();
    }

    @Transactional
    public SystemThreshold updateThreshold(Long id, BigDecimal newValue) {
        SystemThreshold threshold = thresholdRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Threshold not found"));
        threshold.setThresholdValue(newValue);
        return thresholdRepository.save(threshold);
    }

    @Transactional
    public SystemThreshold getOrCreateThreshold(String name, BigDecimal defaultValue, String description) {
        return thresholdRepository.findByThresholdName(name).orElseGet(() -> {
            SystemThreshold newThreshold = SystemThreshold.builder()
                    .thresholdName(name)
                    .thresholdValue(defaultValue)
                    .description(description)
                    .build();
            return thresholdRepository.save(newThreshold);
        });
    }
}
