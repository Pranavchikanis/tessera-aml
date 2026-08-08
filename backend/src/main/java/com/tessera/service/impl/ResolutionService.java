package com.tessera.service.impl;

import com.tessera.dto.MergeRequestDTO;
import com.tessera.dto.ResolutionCandidateResponse;
import com.tessera.entity.CustomerProfile;
import com.tessera.entity.EntityAlias;
import com.tessera.entity.EntityMatchCandidate;
import com.tessera.repository.BankAccountRepository;
import com.tessera.repository.CustomerProfileRepository;
import com.tessera.repository.EntityAliasRepository;
import com.tessera.repository.EntityMatchCandidateRepository;
import com.tessera.utils.LevenshteinDistanceUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResolutionService {

    private final CustomerProfileRepository profileRepository;
    private final EntityMatchCandidateRepository candidateRepository;
    private final EntityAliasRepository aliasRepository;
    private final BankAccountRepository bankAccountRepository;

    @Scheduled(fixedDelay = 60000)
    public void scoreCandidates() {
        log.info("Running Entity Resolution Job...");
        List<CustomerProfile> goldenRecords = profileRepository.findByIsGoldenRecordTrue();

        for (int i = 0; i < goldenRecords.size(); i++) {
            for (int j = i + 1; j < goldenRecords.size(); j++) {
                CustomerProfile p1 = goldenRecords.get(i);
                CustomerProfile p2 = goldenRecords.get(j);

                // Exact match on National ID bypasses fuzzy math
                if (p1.getNationalId() != null && p2.getNationalId() != null &&
                        p1.getNationalId().equals(p2.getNationalId())) {
                    processMatch(p1, p2, 100);
                    continue;
                }

                int nameScore = LevenshteinDistanceUtil.calculateSimilarityPercentage(
                        p1.getFirstName() + " " + (p1.getLastName() == null ? "" : p1.getLastName()),
                        p2.getFirstName() + " " + (p2.getLastName() == null ? "" : p2.getLastName())
                );
                
                int phoneScore = LevenshteinDistanceUtil.calculateSimilarityPercentage(
                        p1.getPhoneNumber(), p2.getPhoneNumber()
                );
                
                int addressScore = LevenshteinDistanceUtil.calculateSimilarityPercentage(
                        p1.getPhysicalAddress(), p2.getPhysicalAddress()
                );

                // Weighted Score: Name 50%, Phone 30%, Address 20%
                int totalScore = (int) Math.round((nameScore * 0.5) + (phoneScore * 0.3) + (addressScore * 0.2));

                if (totalScore >= 70) {
                    processMatch(p1, p2, totalScore);
                }
            }
        }
    }

    private void processMatch(CustomerProfile p1, CustomerProfile p2, int score) {
        if (score >= 90) {
            log.info("Auto-merging profile {} into {}", p2.getId(), p1.getId());
            executeMerge(p1, p2, "Auto-merged by system with score " + score);
        } else {
            // Check if candidate already exists
            Optional<EntityMatchCandidate> existing1 = candidateRepository.findBySourceProfileIdAndTargetProfileId(p1.getId(), p2.getId());
            Optional<EntityMatchCandidate> existing2 = candidateRepository.findBySourceProfileIdAndTargetProfileId(p2.getId(), p1.getId());
            
            if (existing1.isEmpty() && existing2.isEmpty()) {
                EntityMatchCandidate candidate = EntityMatchCandidate.builder()
                        .sourceProfile(p1)
                        .targetProfile(p2)
                        .matchScore(score)
                        .status("PENDING")
                        .build();
                candidateRepository.save(candidate);
                log.info("Created PENDING candidate between {} and {} with score {}", p1.getId(), p2.getId(), score);
            }
        }
    }

    @Transactional
    public void executeMerge(CustomerProfile source, CustomerProfile target, String justification) {
        // Mark target as not golden
        target.setIsGoldenRecord(false);
        profileRepository.save(target);

        // Re-assign bank accounts to source
        bankAccountRepository.reassignCustomer(target, source);

        // Add to Entity Alias
        EntityAlias alias = EntityAlias.builder()
                .customer(source)
                .firstName(target.getFirstName())
                .lastName(target.getLastName())
                .phoneNumber(target.getPhoneNumber())
                .build();
        aliasRepository.save(alias);
    }

    @Transactional(readOnly = true)
    public List<ResolutionCandidateResponse> getPendingCandidates() {
        return candidateRepository.findByStatus("PENDING").stream().map(c -> 
            ResolutionCandidateResponse.builder()
                .candidateId(c.getId())
                .sourceProfileId(c.getSourceProfile().getId())
                .sourceName(c.getSourceProfile().getFirstName() + " " + (c.getSourceProfile().getLastName() == null ? "" : c.getSourceProfile().getLastName()))
                .sourcePhone(c.getSourceProfile().getPhoneNumber())
                .sourceAddress(c.getSourceProfile().getPhysicalAddress())
                .targetProfileId(c.getTargetProfile().getId())
                .targetName(c.getTargetProfile().getFirstName() + " " + (c.getTargetProfile().getLastName() == null ? "" : c.getTargetProfile().getLastName()))
                .targetPhone(c.getTargetProfile().getPhoneNumber())
                .targetAddress(c.getTargetProfile().getPhysicalAddress())
                .matchScore(c.getMatchScore())
                .build()
        ).collect(Collectors.toList());
    }

    @Transactional
    public void processManualMerge(MergeRequestDTO request) {
        EntityMatchCandidate candidate = candidateRepository.findById(request.getCandidateId())
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found"));
        
        if (request.isApprove()) {
            executeMerge(candidate.getSourceProfile(), candidate.getTargetProfile(), request.getJustification());
            candidate.setStatus("APPROVED");
        } else {
            candidate.setStatus("REJECTED");
        }
        
        candidateRepository.save(candidate);
    }
}
