package com.tessera.controller;

import com.tessera.dto.FilterRequestDTO;
import com.tessera.dto.GlobalSearchResponse;
import com.tessera.service.impl.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'OPERATOR')")
    public ResponseEntity<GlobalSearchResponse> search(@RequestParam("q") String query) {
        return ResponseEntity.ok(searchService.performSearch(query));
    }

    @PostMapping("/filter")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'OPERATOR')")
    public ResponseEntity<GlobalSearchResponse> filteredSearch(@RequestBody FilterRequestDTO request) {
        return ResponseEntity.ok(searchService.performFilteredSearch(request));
    }
}
