package com.tessera.controller;

import com.tessera.service.impl.SarVerificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/cases")
@RequiredArgsConstructor
@Slf4j
public class SarVerificationController {

    private final SarVerificationService verificationService;

    @PostMapping("/{id}/verify-sar")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISOR', 'AUDITOR')")
    public ResponseEntity<Boolean> verifySarDocument(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            boolean matches = verificationService.verifySarDocument(id, file.getBytes());
            return ResponseEntity.ok(matches);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        } catch (IOException e) {
            log.error("Failed to read uploaded file for SAR verification", e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
