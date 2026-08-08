package com.tessera.service.impl;

import com.tessera.dto.GraphEdgeDTO;
import com.tessera.dto.GraphNodeDTO;
import com.tessera.dto.GraphResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class GraphTraversalService {

    private final JdbcTemplate jdbcTemplate;

    @Transactional(readOnly = true)
    public GraphResponseDTO traverseGraph(Long startingAccountId, int maxDepth) {
        if (maxDepth > 3) maxDepth = 3; // Circuit breaker limit

        String recursiveQuery = 
            "WITH RECURSIVE tx_path AS (" +
            "    SELECT " +
            "        id, sender_account_id, receiver_account_id, amount, " +
            "        CAST(CONCAT(sender_account_id, '-', receiver_account_id) AS CHAR(1000)) as path, " +
            "        1 as depth " +
            "    FROM transaction_logs " +
            "    WHERE sender_account_id = ? OR receiver_account_id = ? " +
            "    UNION ALL " +
            "    SELECT " +
            "        t.id, t.sender_account_id, t.receiver_account_id, t.amount, " +
            "        CONCAT(p.path, ',', t.sender_account_id, '-', t.receiver_account_id), " +
            "        p.depth + 1 " +
            "    FROM transaction_logs t " +
            "    INNER JOIN tx_path p ON t.sender_account_id = p.receiver_account_id OR t.receiver_account_id = p.sender_account_id " +
            "    WHERE p.depth < ? " +
            "      AND NOT FIND_IN_SET(CONCAT(t.sender_account_id, '-', t.receiver_account_id), p.path) " +
            ") " +
            "SELECT DISTINCT id, sender_account_id, receiver_account_id, amount FROM tx_path LIMIT 150"; // Limit 150 for circuit breaker

        List<Map<String, Object>> txRows = jdbcTemplate.queryForList(recursiveQuery, startingAccountId, startingAccountId, maxDepth);

        Set<Long> involvedAccountIds = new HashSet<>();
        involvedAccountIds.add(startingAccountId);

        List<GraphEdgeDTO> edges = new ArrayList<>();
        
        for (Map<String, Object> row : txRows) {
            Long senderId = ((Number) row.get("sender_account_id")).longValue();
            Long receiverId = ((Number) row.get("receiver_account_id")).longValue();
            Double amount = ((Number) row.get("amount")).doubleValue();
            
            involvedAccountIds.add(senderId);
            involvedAccountIds.add(receiverId);
            
            String color = amount >= 50000 ? "#F43F5E" : "#848484";
            
            edges.add(GraphEdgeDTO.builder()
                .id("E-" + row.get("id"))
                .from("A-" + senderId)
                .to("A-" + receiverId)
                .label("₹" + amount)
                .value(amount)
                .color(color)
                .build());
        }

        List<GraphNodeDTO> nodes = new ArrayList<>();
        Set<Long> involvedCustomerIds = new HashSet<>();
        
        if (!involvedAccountIds.isEmpty()) {
            String accIdList = String.join(",", involvedAccountIds.stream().map(String::valueOf).toArray(String[]::new));
            List<Map<String, Object>> accountRows = jdbcTemplate.queryForList("SELECT id, customer_id, account_number FROM bank_accounts WHERE id IN (" + accIdList + ")");
            
            for (Map<String, Object> row : accountRows) {
                Long accId = ((Number) row.get("id")).longValue();
                Long custId = ((Number) row.get("customer_id")).longValue();
                String accNum = (String) row.get("account_number");
                
                involvedCustomerIds.add(custId);
                
                nodes.add(GraphNodeDTO.builder()
                    .id("A-" + accId)
                    .label(accNum)
                    .group("ACCOUNT")
                    .title("Account ID: " + accId)
                    .build());
                
                edges.add(GraphEdgeDTO.builder()
                    .id("EC-" + accId)
                    .from("C-" + custId)
                    .to("A-" + accId)
                    .label("OWNS")
                    .value(1.0)
                    .color("#cccccc")
                    .build());
            }
        }
        
        if (!involvedCustomerIds.isEmpty()) {
            String custIdList = String.join(",", involvedCustomerIds.stream().map(String::valueOf).toArray(String[]::new));
            List<Map<String, Object>> custRows = jdbcTemplate.queryForList("SELECT id, first_name, last_name FROM customer_profiles WHERE id IN (" + custIdList + ")");
            
            for (Map<String, Object> row : custRows) {
                Long custId = ((Number) row.get("id")).longValue();
                String firstName = (String) row.get("first_name");
                String lastName = (String) row.get("last_name");
                
                nodes.add(GraphNodeDTO.builder()
                    .id("C-" + custId)
                    .label(firstName + " " + (lastName != null ? lastName : ""))
                    .group("PERSON")
                    .title("Customer ID: " + custId)
                    .build());
            }
        }

        return GraphResponseDTO.builder()
            .nodes(nodes)
            .edges(edges)
            .build();
    }
}
