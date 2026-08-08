package com.tessera.service.impl;

import com.tessera.dto.GlobalSearchResponse;
import com.tessera.repository.CustomerProfileRepository;
import com.tessera.repository.TransactionLogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private CustomerProfileRepository profileRepository;

    @Mock
    private TransactionLogRepository transactionLogRepository;

    @InjectMocks
    private SearchService searchService;

    @Test
    void performSearch_ParsesBooleanQueryWithoutError() {
        when(profileRepository.findAll(any(Specification.class))).thenReturn(Collections.emptyList());
        when(transactionLogRepository.findAll(any(Specification.class))).thenReturn(Collections.emptyList());

        GlobalSearchResponse response = searchService.performSearch("Verma AND Fraud OR NOT Scam");

        assertNotNull(response);
        assertNotNull(response.getProfiles());
        assertNotNull(response.getTransactions());
    }
}
