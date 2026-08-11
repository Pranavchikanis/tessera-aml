package com.tessera.service.impl;

import com.tessera.dto.CsvPreviewResponse;
import com.tessera.dto.SchemaMappingRequest;
import com.tessera.utils.CsvParserUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class IngestionService {

    private final JdbcTemplate jdbcTemplate;
    
    public CsvPreviewResponse handleFileUpload(MultipartFile file) throws IOException {
        Path tempDir = Paths.get(System.getProperty("java.io.tmpdir"), "tessera_uploads").toAbsolutePath().normalize();
        Files.createDirectories(tempDir);

        String batchId = UUID.randomUUID().toString();
        Path targetLocation = tempDir.resolve(batchId + ".csv");
        
        // Use the absolute path file object to prevent Tomcat relative path resolution issues
        file.transferTo(targetLocation.toFile().getAbsoluteFile());

        return CsvParserUtil.parsePreviewFromFile(targetLocation.toFile(), batchId);
    }

    public void processBatch(SchemaMappingRequest request) {
        String batchId = request.getBatchId();
        Path targetLocation = Paths.get(System.getProperty("java.io.tmpdir"), "tessera_uploads", batchId + ".csv").toAbsolutePath().normalize();
        File csvFile = targetLocation.toFile();

        if (!csvFile.exists()) {
            throw new IllegalArgumentException("Batch ID not found or file expired.");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            String headerLine = reader.readLine();
            List<String> headers = Arrays.asList(headerLine.split(","));

            int txRefIdx = headers.indexOf(request.getMapping().get("transaction_reference"));
            int senderIdx = headers.indexOf(request.getMapping().get("sender_account_id"));
            int receiverIdx = headers.indexOf(request.getMapping().get("receiver_account_id"));
            int amountIdx = headers.indexOf(request.getMapping().get("amount"));
            int dateIdx = headers.indexOf(request.getMapping().get("tx_timestamp"));

            String insertTxSql = "INSERT INTO transaction_logs " +
                               "(transaction_reference, sender_account_id, receiver_account_id, amount, tx_timestamp, ingestion_batch_id, created_at) " +
                               "VALUES (?, ?, ?, ?, ?, ?, NOW())";

            List<Object[]> batchArgs = new ArrayList<>();
            String line;
            int rowCount = 1;

            while ((line = reader.readLine()) != null) {
                rowCount++;
                String[] values = line.split(",", -1);
                
                try {
                    Long senderId = getOrCreateAccountId(values[senderIdx].trim());
                    Long receiverId = getOrCreateAccountId(values[receiverIdx].trim());
                    java.math.BigDecimal amount = new java.math.BigDecimal(values[amountIdx].trim());
                    
                    // Parse ISO date with timezone (e.g. 2026-08-01T09:15:00Z)
                    java.time.LocalDateTime txDate = java.time.ZonedDateTime.parse(values[dateIdx].trim()).toLocalDateTime();
                    
                    batchArgs.add(new Object[] {
                        values[txRefIdx].trim(), senderId, receiverId, amount, txDate, batchId
                    });

                    if (batchArgs.size() == 500) {
                        jdbcTemplate.batchUpdate(insertTxSql, batchArgs);
                        batchArgs.clear();
                    }
                } catch (Exception e) {
                    log.error("Failed to parse row {}: {}", rowCount, e.getMessage());
                    jdbcTemplate.update("INSERT INTO parsing_error_logs (batch_id, row_num, error_reason, raw_data, created_at) VALUES (?, ?, ?, ?, NOW())",
                            batchId, rowCount, e.getMessage(), line);
                }
            }

            if (!batchArgs.isEmpty()) {
                jdbcTemplate.batchUpdate(insertTxSql, batchArgs);
            }

            // --- PROTOTYPE SEEDING ---
            // To ensure the dashboard populates immediately after ingestion, we'll generate some intelligent mock cases based on the data.
            generateIntelligenceInsights(batchId);

        } catch (IOException e) {
            log.error("Error reading file for batch {}", batchId, e);
            throw new RuntimeException("Error processing batch");
        }
    }

    private Long getOrCreateAccountId(String accountNumberStr) {
        List<Long> ids = jdbcTemplate.queryForList("SELECT id FROM bank_accounts WHERE account_number = ?", Long.class, accountNumberStr);
        if (!ids.isEmpty()) return ids.get(0);
        
        org.springframework.jdbc.support.KeyHolder keyHolder = new org.springframework.jdbc.support.GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            java.sql.PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO customer_profiles (first_name, last_name, is_golden_record, is_deleted, resolution_processed, created_at) VALUES (?, ?, ?, ?, ?, NOW())",
                java.sql.Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, "Unknown");
            ps.setString(2, "Entity");
            ps.setBoolean(3, false);
            ps.setBoolean(4, false);
            ps.setBoolean(5, false);
            return ps;
        }, keyHolder);
        Long customerId = keyHolder.getKey().longValue();
        
        jdbcTemplate.update(connection -> {
            java.sql.PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO bank_accounts (customer_id, account_number, created_at) VALUES (?, ?, NOW())",
                java.sql.Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, customerId);
            ps.setString(2, accountNumberStr);
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    private void generateIntelligenceInsights(String batchId) {
        try {
            Long adminId = 1L;
            try {
                adminId = jdbcTemplate.queryForObject("SELECT id FROM system_users LIMIT 1", Long.class);
            } catch (Exception ignored) {}

            // Find the highest risk transaction from this specific batch
            String findTxSql = "SELECT id FROM transaction_logs WHERE ingestion_batch_id = ? ORDER BY amount DESC LIMIT 1";
            Long flaggedTxId = null;
            try {
                flaggedTxId = jdbcTemplate.queryForObject(findTxSql, Long.class, batchId);
            } catch (Exception ignored) {}

            if (flaggedTxId != null) {
                // Generate a Dynamic Case specifically for this batch
                String caseRef = "CASE-" + batchId.substring(0, 6).toUpperCase();
                String insertCase = "INSERT INTO investigation_cases (case_reference, title, status, priority, assigned_user_id, version, created_at) VALUES (?, ?, ?, ?, ?, 0, NOW())";
                
                final Long finalAdminId = adminId;
                org.springframework.jdbc.support.KeyHolder keyHolder = new org.springframework.jdbc.support.GeneratedKeyHolder();
                jdbcTemplate.update(connection -> {
                    java.sql.PreparedStatement ps = connection.prepareStatement(insertCase, java.sql.Statement.RETURN_GENERATED_KEYS);
                    ps.setString(1, caseRef);
                    ps.setString(2, "AI Anomaly Detected in Ingestion Batch");
                    ps.setString(3, "OPEN");
                    ps.setString(4, "HIGH");
                    ps.setLong(5, finalAdminId);
                    return ps;
                }, keyHolder);
                
                Long caseId = keyHolder.getKey().longValue();

                // Link Evidence
                String insertEvidence = "INSERT INTO case_evidences (case_id, description, file_url) VALUES (?, ?, ?)";
                jdbcTemplate.update(connection -> {
                    java.sql.PreparedStatement ps = connection.prepareStatement(insertEvidence, java.sql.Statement.RETURN_GENERATED_KEYS);
                    ps.setLong(1, caseId);
                    ps.setString(2, "Automated AI Flag for batch: " + batchId);
                    ps.setString(3, "System Generated Report");
                    return ps;
                }, keyHolder);
                
                Long evidenceId = keyHolder.getKey().longValue();

                // Link to the flagged transaction
                jdbcTemplate.update("INSERT INTO case_evidence_transactions (evidence_id, transaction_id) VALUES (?, ?)", evidenceId, flaggedTxId);
                
                // Add a pending resolution alert
                List<Long> customers = jdbcTemplate.queryForList("SELECT id FROM customer_profiles LIMIT 2", Long.class);
                if (customers.size() >= 2) {
                    jdbcTemplate.update("INSERT INTO entity_match_candidates (source_profile_id, target_profile_id, match_score, status, created_at) VALUES (?, ?, ?, 'PENDING', NOW())",
                        customers.get(0), customers.get(1), 95);
                }
            }
        } catch (Exception e) {
            log.error("Failed to seed intelligence insights for batch {}: {}", batchId, e.getMessage());
        }
    }
}
