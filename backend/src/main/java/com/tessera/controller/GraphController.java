package com.tessera.controller;

import com.tessera.dto.GraphResponseDTO;
import com.tessera.service.impl.GraphTraversalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/network")
@RequiredArgsConstructor
public class GraphController {

    private final GraphTraversalService graphTraversalService;

    @GetMapping("/traverse")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<GraphResponseDTO> traverseGraph(
            @RequestParam("id") Long accountId,
            @RequestParam(value = "depth", defaultValue = "2") int depth) {
        
        return ResponseEntity.ok(graphTraversalService.traverseGraph(accountId, depth));
    }
}
