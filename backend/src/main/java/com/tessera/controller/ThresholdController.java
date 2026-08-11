package com.tessera.controller;

import com.tessera.entity.SystemThreshold;
import com.tessera.service.impl.ThresholdService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/thresholds")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ThresholdController {

    private final ThresholdService thresholdService;

    @GetMapping
    public ResponseEntity<List<SystemThreshold>> getThresholds() {
        return ResponseEntity.ok(thresholdService.getAllThresholds());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SystemThreshold> updateThreshold(@PathVariable Long id, @Valid @RequestBody ThresholdUpdateRequest request) {
        return ResponseEntity.ok(thresholdService.updateThreshold(id, request.getThresholdValue()));
    }

    @Data
    public static class ThresholdUpdateRequest {
        @NotNull(message = "Threshold value is required")
        private BigDecimal thresholdValue;
    }
}
