package com.tessera.service.impl;

import com.tessera.entity.CustomerProfile;
import com.tessera.repository.CustomerProfileRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ResolutionServiceScalabilityTest {

    @Mock
    private CustomerProfileRepository profileRepository;

    @Mock
    private ThresholdService thresholdService;
    
    @Mock
    private com.tessera.repository.BankAccountRepository bankAccountRepository;

    @Mock
    private com.tessera.repository.EntityAliasRepository aliasRepository;

    @Mock
    private com.tessera.repository.EntityMatchCandidateRepository candidateRepository;
    
    @Mock
    private com.tessera.repository.SystemNotificationRepository notificationRepository;

    @InjectMocks
    private ResolutionService resolutionService;

    @Test
    void testO1IdlingWhenNoDirtyRecords() {
        when(profileRepository.findByIsGoldenRecordTrueAndResolutionProcessedFalse())
                .thenReturn(Collections.emptyList());

        resolutionService.scoreCandidates();

        // Should not query golden records if dirty queue is empty
        verify(profileRepository, never()).findByIsGoldenRecordTrue();
    }

    @Test
    void testIncrementalProcessing() {
        CustomerProfile dirty = new CustomerProfile();
        dirty.setId(1L);
        dirty.setResolutionProcessed(false);

        CustomerProfile golden1 = new CustomerProfile();
        golden1.setId(2L);
        CustomerProfile golden2 = new CustomerProfile();
        golden2.setId(3L);

        when(profileRepository.findByIsGoldenRecordTrueAndResolutionProcessedFalse())
                .thenReturn(List.of(dirty));
        when(profileRepository.findByIsGoldenRecordTrue())
                .thenReturn(List.of(dirty, golden1, golden2)); // golden includes dirty usually

        when(thresholdService.getThreshold(eq("RESOLUTION_REVIEW_MIN"), any())).thenReturn(new java.math.BigDecimal("70"));
        when(thresholdService.getThreshold(eq("RESOLUTION_AUTO_MERGE_MIN"), any())).thenReturn(new java.math.BigDecimal("90"));

        resolutionService.scoreCandidates();

        verify(profileRepository).save(dirty);
        assert(dirty.getResolutionProcessed());
    }
}
