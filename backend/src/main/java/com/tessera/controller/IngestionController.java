package com.tessera.controller;

import com.tessera.dto.CsvPreviewResponse;
import com.tessera.dto.SchemaMappingRequest;
import com.tessera.service.impl.IngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/v1/ingestion")
@RequiredArgsConstructor
public class IngestionController {

    private final IngestionService ingestionService;

    @PostMapping("/upload")
    @PreAuthorize("hasAnyRole('ADMIN', 'OPERATOR')")
    public ResponseEntity<CsvPreviewResponse> uploadCsv(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        CsvPreviewResponse response = ingestionService.handleFileUpload(file);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/map-schema")
    @PreAuthorize("hasAnyRole('ADMIN', 'OPERATOR')")
    public ResponseEntity<Map<String, String>> mapSchema(@RequestBody SchemaMappingRequest request) {
        // Run asynchronously so we can return a 202 Accepted immediately
        CompletableFuture.runAsync(() -> ingestionService.processBatch(request));
        
        return ResponseEntity.accepted().body(Map.of(
            "message", "Batch processing started",
            "batchId", request.getBatchId()
        ));
    }
}
