package com.tessera.service.impl;

import com.tessera.entity.InvestigationCase;
import com.tessera.repository.InvestigationCaseRepository;
import com.tessera.utils.CryptoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class SarVerificationService {

    private final InvestigationCaseRepository caseRepository;

    @Transactional(readOnly = true)
    public boolean verifySarDocument(Long caseId, byte[] fileBytes) {
        Optional<InvestigationCase> invCaseOpt = caseRepository.findById(caseId);
        if (invCaseOpt.isEmpty()) {
            throw new IllegalArgumentException("Case not found");
        }
        
        InvestigationCase invCase = invCaseOpt.get();
        if (invCase.getSarHash() == null) {
            log.warn("Attempted to verify SAR for Case {}, but no hash exists on record.", caseId);
            return false; // No hash to compare against
        }
        
        String uploadedHash = CryptoUtil.calculateSha256(fileBytes);
        boolean matches = invCase.getSarHash().equals(uploadedHash);
        
        log.info("SAR Verification for Case {}: Result={}, Expected={}, Actual={}", 
            caseId, matches, invCase.getSarHash(), uploadedHash);
            
        return matches;
    }
}
