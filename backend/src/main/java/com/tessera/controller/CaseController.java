package com.tessera.controller;

import com.tessera.dto.*;
import com.tessera.service.impl.CaseManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/cases")
@RequiredArgsConstructor
public class CaseController {

    private final CaseManagementService caseManagementService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<InvestigationCaseDTO> createCase(
            @RequestBody CreateCaseRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(caseManagementService.createCase(request, email));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<List<InvestigationCaseDTO>> getAllCases() {
        return ResponseEntity.ok(caseManagementService.getAllCases());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<InvestigationCaseDTO> getCase(@PathVariable Long id) {
        return ResponseEntity.ok(caseManagementService.getCase(id));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<InvestigationCaseDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request,
            Authentication authentication) {
        String newStatus = request.get("status");
        String email = authentication.getName();
        String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst().orElse("");

        return ResponseEntity.ok(caseManagementService.updateCaseStatus(id, newStatus, email, role));
    }

    @PostMapping("/{id}/notes")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<CaseNoteDTO> addNote(
            @PathVariable Long id,
            @RequestBody AddNoteRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(caseManagementService.addNote(id, request, email));
    }

    @PostMapping("/{id}/evidence")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<CaseEvidenceDTO> addEvidence(
            @PathVariable Long id,
            @RequestBody AddEvidenceRequest request) {
        return ResponseEntity.ok(caseManagementService.addEvidence(id, request));
    }
}
