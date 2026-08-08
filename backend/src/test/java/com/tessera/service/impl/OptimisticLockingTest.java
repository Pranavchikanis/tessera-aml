package com.tessera.service.impl;

import com.tessera.entity.InvestigationCase;
import com.tessera.repository.InvestigationCaseRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class OptimisticLockingTest {

    @Autowired
    private InvestigationCaseRepository caseRepository;
    
    @Autowired
    private com.tessera.repository.SystemUserRepository userRepository;

    @Test
    void testConcurrentCaseUpdates() {
        String uuid = java.util.UUID.randomUUID().toString().substring(0, 8);
        com.tessera.entity.SystemUser user = new com.tessera.entity.SystemUser();
        user.setEmail("testlock" + uuid + "@tessera.com");
        user.setPasswordHash("hash");
        user.setRole("ROLE_ADMIN");
        user = userRepository.save(user);

        InvestigationCase invCase = new InvestigationCase();
        invCase.setCaseReference("TL-" + uuid);
        invCase.setTitle("Test Case");
        invCase.setStatus("NEW");
        invCase.setPriority("LOW");
        invCase.setAssignedUser(user);
        invCase.setVersion(0L);
        invCase = caseRepository.save(invCase);

        // Fetch same entity in two distinct detached objects
        InvestigationCase thread1Case = caseRepository.findById(invCase.getId()).get();
        InvestigationCase thread2Case = caseRepository.findById(invCase.getId()).get();

        thread1Case.setStatus("UNDER_INVESTIGATION");
        caseRepository.saveAndFlush(thread1Case); // Version bumps to 1

        thread2Case.setStatus("PENDING_REVIEW");
        
        // Save from thread2 should fail because it has version 0 but DB is at 1
        assertThrows(ObjectOptimisticLockingFailureException.class, () -> {
            caseRepository.saveAndFlush(thread2Case);
        });
    }
}
