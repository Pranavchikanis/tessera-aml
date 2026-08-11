package com.tessera.service.impl;

import com.tessera.entity.InvestigationCase;
import com.tessera.repository.InvestigationCaseRepository;
import com.tessera.utils.CryptoUtil;
import com.tessera.utils.PdfGeneratorUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class SarExportService {

    private final InvestigationCaseRepository caseRepository;

    @Transactional
    public byte[] exportSarPdf(Long caseId) {
        InvestigationCase invCase = caseRepository.findById(caseId)
                .orElseThrow(() -> new IllegalArgumentException("Case not found"));

        if (!"CLOSED".equalsIgnoreCase(invCase.getStatus())) {
            throw new IllegalStateException("SAR can only be exported for CLOSED cases");
        }

        byte[] pdfBytes = PdfGeneratorUtil.generateSarPdf(invCase);
        
        // Calculate SHA-256 for logging and verification
        String sha256 = CryptoUtil.calculateSha256(pdfBytes);
        log.info("Generated SAR PDF for Case {} with SHA-256: {}", caseId, sha256);
        
        // Persist the hash for non-repudiation
        invCase.setSarHash(sha256);
        caseRepository.save(invCase);

        return pdfBytes;
    }
}
