package com.tessera.controller;

import com.tessera.dto.MergeRequestDTO;
import com.tessera.dto.ResolutionCandidateResponse;
import com.tessera.service.impl.ResolutionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/resolution")
@RequiredArgsConstructor
public class ResolutionController {

    private final ResolutionService resolutionService;

    @GetMapping("/candidates")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<List<ResolutionCandidateResponse>> getPendingCandidates() {
        return ResponseEntity.ok(resolutionService.getPendingCandidates());
    }

    @PostMapping("/merge")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<Void> processMerge(@RequestBody MergeRequestDTO request) {
        if (request.getJustification() == null || request.getJustification().length() < 15) {
            return ResponseEntity.badRequest().build();
        }
        resolutionService.processManualMerge(request);
        return ResponseEntity.ok().build();
    }
}
