package com.tessera.service.impl;

import com.tessera.dto.CsvPreviewResponse;
import com.tessera.dto.SchemaMappingRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
public class BenchmarkPerformanceTest {

    @Autowired
    private IngestionService ingestionService;

    @Autowired
    private ResolutionService resolutionService;

    @Autowired
    private GraphTraversalService graphService;

    @Test
    public void runBenchmark() throws Exception {
        System.out.println("--- Tessera Internal Performance Benchmark ---");
        int NUM_ROWS = 5000; // Testing 5k rows for ingestion
        
        System.out.println("Generating " + NUM_ROWS + " synthetic rows...");
        StringBuilder csvData = new StringBuilder("transaction_reference,sender_account_id,sender_name,receiver_account_id,receiver_name,amount,currency,tx_timestamp,transaction_type,description\n");
        for (int i = 0; i < NUM_ROWS; i++) {
            csvData.append("TX-BENCH-").append(i).append(",CUST-1,Test Sender 1,CUST-2,Test Receiver 2,100.00,INR,2023-10-01T10:00:00Z,TRANSFER,Benchmark Data\n");
        }

        MockMultipartFile file = new MockMultipartFile("file", "benchmark.csv", "text/csv", csvData.toString().getBytes(StandardCharsets.UTF_8));
        
        System.out.println("1. Ingestion Performance");
        long start = System.currentTimeMillis();
        
        CsvPreviewResponse previewResponse = ingestionService.handleFileUpload(file);
        
        Map<String, String> mapping = new HashMap<>();
        mapping.put("transaction_reference", "transaction_reference");
        mapping.put("sender_account_id", "sender_account_id");
        mapping.put("receiver_account_id", "receiver_account_id");
        mapping.put("amount", "amount");
        mapping.put("tx_timestamp", "tx_timestamp");
        
        SchemaMappingRequest request = new SchemaMappingRequest(previewResponse.getBatchId(), mapping);
        
        ingestionService.processBatch(request);
        
        long ingestionTime = System.currentTimeMillis() - start;
        System.out.println("Ingestion Time for " + NUM_ROWS + " rows: " + ingestionTime + " ms");
        System.out.println("Throughput: " + (NUM_ROWS / (ingestionTime / 1000.0)) + " rows/sec");

        System.out.println("\n2. Entity Resolution Performance");
        start = System.currentTimeMillis();
        resolutionService.scoreCandidates();
        long resolutionTime = System.currentTimeMillis() - start;
        System.out.println("Resolution Time: " + resolutionTime + " ms");

        System.out.println("\n3. Graph Traversal Performance");
        // Ensure a profile exists for CUST-1
        try {
            for (int depth = 1; depth <= 3; depth++) {
                start = System.currentTimeMillis();
                // 1 is likely the ID of CUST-1 created during ingestion
                graphService.traverseGraph(1L, depth);
                long graphTime = System.currentTimeMillis() - start;
                System.out.println("Depth " + depth + " Graph Traversal Time: " + graphTime + " ms");
            }
        } catch(Exception e) {
            System.out.println("Graph failed (maybe ID isn't 1): " + e.getMessage());
        }
        System.out.println("--- Benchmark Complete ---");
    }
}
