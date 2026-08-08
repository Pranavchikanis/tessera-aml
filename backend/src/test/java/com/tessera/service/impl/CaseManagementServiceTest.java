package com.tessera.service.impl;

import com.tessera.dto.CreateCaseRequest;
import com.tessera.entity.InvestigationCase;
import com.tessera.entity.SystemUser;
import com.tessera.repository.InvestigationCaseRepository;
import com.tessera.repository.SystemUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class CaseManagementServiceTest {

    @Mock
    private InvestigationCaseRepository caseRepository;

    @Mock
    private SystemUserRepository userRepository;

    @InjectMocks
    private CaseManagementService caseManagementService;

    @BeforeEach
    void setUp() {
        SystemUser user = new SystemUser();
        user.setEmail("admin@test.com");
        when(userRepository.findByEmail("admin@test.com")).thenReturn(Optional.of(user));
    }

    @Test
    void testStateTransitionBoundaries() {
        InvestigationCase closedCase = new InvestigationCase();
        closedCase.setId(1L);
        closedCase.setStatus("CLOSED");

        when(caseRepository.findById(1L)).thenReturn(Optional.of(closedCase));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            caseManagementService.updateCaseStatus(1L, "UNDER_INVESTIGATION", "admin@test.com", "ROLE_ADMIN");
        });

        assertEquals("Cannot modify a closed case", exception.getMessage());
    }

    @Test
    void testAnalystCannotApprove() {
        InvestigationCase openCase = new InvestigationCase();
        openCase.setId(2L);
        openCase.setStatus("PENDING_REVIEW");

        when(caseRepository.findById(2L)).thenReturn(Optional.of(openCase));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            caseManagementService.updateCaseStatus(2L, "CLOSED", "analyst@test.com", "ROLE_ANALYST");
        });

        assertEquals("Only supervisors/admins can close a case", exception.getMessage());
    }
}
