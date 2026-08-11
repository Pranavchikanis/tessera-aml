package com.tessera.service.impl;

import com.tessera.dto.MergeRequestDTO;
import com.tessera.dto.ResolutionCandidateResponse;
import com.tessera.entity.CustomerProfile;
import com.tessera.entity.EntityAlias;
import com.tessera.entity.EntityMatchCandidate;
import com.tessera.entity.SystemNotification;
import com.tessera.repository.BankAccountRepository;
import com.tessera.repository.CustomerProfileRepository;
import com.tessera.repository.EntityAliasRepository;
import com.tessera.repository.EntityMatchCandidateRepository;
import com.tessera.repository.SystemNotificationRepository;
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
    private final ThresholdService thresholdService;
    private final SystemNotificationRepository notificationRepository;

    @Scheduled(fixedDelay = 60000)
    public void scoreCandidates() {
        log.info("Running Entity Resolution Job...");
        List<CustomerProfile> dirtyProfiles = profileRepository.findByIsGoldenRecordTrueAndResolutionProcessedFalse();
        if (dirtyProfiles.isEmpty()) {
            return; // O(1) idling
        }

        List<CustomerProfile> goldenRecords = profileRepository.findByIsGoldenRecordTrue();

        int reviewMin = thresholdService.getThreshold("RESOLUTION_REVIEW_MIN", new java.math.BigDecimal("70")).intValue();
        int autoMergeMin = thresholdService.getThreshold("RESOLUTION_AUTO_MERGE_MIN", new java.math.BigDecimal("90")).intValue();

        for (CustomerProfile dirty : dirtyProfiles) {
            for (CustomerProfile golden : goldenRecords) {
                if (dirty.getId().equals(golden.getId())) continue;

                // Exact match on National ID bypasses fuzzy math
                if (dirty.getNationalId() != null && golden.getNationalId() != null &&
                        dirty.getNationalId().equals(golden.getNationalId())) {
                    processMatch(dirty, golden, 100, autoMergeMin);
                    continue;
                }

                int nameScore = LevenshteinDistanceUtil.calculateSimilarityPercentage(
                        dirty.getFirstName() + " " + (dirty.getLastName() == null ? "" : dirty.getLastName()),
                        golden.getFirstName() + " " + (golden.getLastName() == null ? "" : golden.getLastName())
                );
                
                int phoneScore = LevenshteinDistanceUtil.calculateSimilarityPercentage(
                        dirty.getPhoneNumber(), golden.getPhoneNumber()
                );
                
                int addressScore = LevenshteinDistanceUtil.calculateSimilarityPercentage(
                        dirty.getPhysicalAddress(), golden.getPhysicalAddress()
                );

                // Weighted Score: Name 50%, Phone 30%, Address 20%
                int totalScore = (int) Math.round((nameScore * 0.5) + (phoneScore * 0.3) + (addressScore * 0.2));

                if (totalScore >= reviewMin) {
                    processMatch(dirty, golden, totalScore, autoMergeMin);
                }
            }
            
            // Mark processed
            dirty.setResolutionProcessed(true);
            profileRepository.save(dirty);
        }
    }

    private void processMatch(CustomerProfile p1, CustomerProfile p2, int score, int autoMergeMin) {
        if (score >= autoMergeMin) {
            log.info("Auto-merging profile {} into {}", p2.getId(), p1.getId());
            executeMerge(p1, p2, "Auto-merged by system with score " + score);
            createNotificationToAdmins("Auto-Merge Executed", "Profiles " + p1.getId() + " and " + p2.getId() + " were automatically merged with score " + score);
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
                createNotificationToAdmins("New Resolution Candidate", "Profiles " + p1.getId() + " and " + p2.getId() + " require manual review (Score: " + score + ")");
            }
        }
    }

    private void createNotificationToAdmins(String title, String message) {
        SystemNotification notification = SystemNotification.builder()
                .userId(1L) // Simplified: Admin is user 1 for MVP
                .title(title)
                .message(message)
                .isRead(false)
                .build();
        notificationRepository.save(notification);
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
