package com.tessera.service.impl;

import com.tessera.dto.MergeRequestDTO;
import com.tessera.entity.CustomerProfile;
import com.tessera.entity.TransactionLog;
import com.tessera.repository.CustomerProfileRepository;
import com.tessera.repository.EntityMatchCandidateRepository;
import com.tessera.repository.TransactionLogRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ResolutionServiceTest {

    @Autowired
    private ResolutionService resolutionService;

    @Autowired
    private CustomerProfileRepository customerRepository;

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Test
    void testCascadingUpdateOnMerge() {
        // Setup DB state
    }
}
