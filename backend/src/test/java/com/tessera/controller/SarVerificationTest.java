package com.tessera.controller;

import com.tessera.entity.InvestigationCase;
import com.tessera.service.impl.SarVerificationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SarVerificationTest {

    @Mock
    private SarVerificationService verificationService;

    @InjectMocks
    private SarVerificationController verificationController;

    @Test
    void testVerifySarDocumentSuccess() throws Exception {
        InvestigationCase invCase = new InvestigationCase();
        invCase.setId(1L);
        
        byte[] fileBytes = "test pdf content".getBytes();
        when(verificationService.verifySarDocument(eq(1L), any(byte[].class))).thenReturn(true);
        
        MockMultipartFile file = new MockMultipartFile("file", "test.pdf", "application/pdf", fileBytes);
        
        ResponseEntity<Boolean> response = verificationController.verifySarDocument(1L, file);
        assertEquals(200, response.getStatusCode().value());
        assertTrue(response.getBody());
    }
    
    @Test
    void testVerifySarDocumentTampered() throws Exception {
        InvestigationCase invCase = new InvestigationCase();
        invCase.setId(1L);
        
        byte[] originalBytes = "test pdf content".getBytes();
        when(verificationService.verifySarDocument(eq(1L), any(byte[].class))).thenReturn(false);
        
        byte[] tamperedBytes = "test pdf content tampered".getBytes();
        MockMultipartFile file = new MockMultipartFile("file", "test.pdf", "application/pdf", tamperedBytes);
        
        ResponseEntity<Boolean> response = verificationController.verifySarDocument(1L, file);
        assertEquals(200, response.getStatusCode().value());
        assertFalse(response.getBody());
    }
}
