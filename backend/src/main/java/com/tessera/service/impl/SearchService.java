package com.tessera.service.impl;

import com.tessera.dto.GlobalSearchResponse;
import com.tessera.entity.CustomerProfile;
import com.tessera.entity.TransactionLog;
import com.tessera.repository.CustomerProfileRepository;
import com.tessera.repository.TransactionLogRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final CustomerProfileRepository profileRepository;
    private final TransactionLogRepository transactionLogRepository;

    public GlobalSearchResponse performSearch(String query) {
        Specification<CustomerProfile> profileSpec = buildProfileSpec(query);
        List<CustomerProfile> profiles = profileRepository.findAll(profileSpec);

        Specification<TransactionLog> txSpec = buildTxSpec(query);
        List<TransactionLog> transactions = transactionLogRepository.findAll(txSpec);

        return GlobalSearchResponse.builder()
                .profiles(profiles.stream().map(p -> GlobalSearchResponse.ProfileResult.builder()
                        .id(p.getId())
                        .name(p.getFirstName() + " " + (p.getLastName() == null ? "" : p.getLastName()))
                        .nationalId(p.getNationalId())
                        .type("CustomerProfile")
                        .build()).collect(Collectors.toList()))
                .transactions(transactions.stream().map(t -> GlobalSearchResponse.TransactionResult.builder()
                        .id(t.getId())
                        .reference(t.getTransactionReference())
                        .amount(t.getAmount().toString())
                        .type("TransactionLog")
                        .build()).collect(Collectors.toList()))
                .build();
    }

    // A simplified Boolean search parser for MVP
    private Specification<CustomerProfile> buildProfileSpec(String query) {
        return (root, cq, cb) -> {
            if (query == null || query.trim().isEmpty()) return cb.conjunction();
            
            String[] orTokens = query.split(" OR ");
            List<Predicate> orPredicates = new ArrayList<>();
            
            for (String orToken : orTokens) {
                String[] andTokens = orToken.split(" AND ");
                List<Predicate> andPredicates = new ArrayList<>();
                
                for (String andToken : andTokens) {
                    andToken = andToken.trim();
                    boolean isNot = andToken.startsWith("NOT ");
                    if (isNot) {
                        andToken = andToken.substring(4).trim();
                    }
                    
                    String likePattern = "%" + andToken + "%";
                    Predicate p = cb.or(
                            cb.like(root.get("firstName"), likePattern),
                            cb.like(root.get("lastName"), likePattern),
                            cb.like(root.get("nationalId"), likePattern)
                    );
                    
                    if (isNot) {
                        andPredicates.add(cb.not(p));
                    } else {
                        andPredicates.add(p);
                    }
                }
                orPredicates.add(cb.and(andPredicates.toArray(new Predicate[0])));
            }
            
            return cb.or(orPredicates.toArray(new Predicate[0]));
        };
    }

    private Specification<TransactionLog> buildTxSpec(String query) {
        return (root, cq, cb) -> {
            if (query == null || query.trim().isEmpty()) return cb.conjunction();
            
            String[] orTokens = query.split(" OR ");
            List<Predicate> orPredicates = new ArrayList<>();
            
            for (String orToken : orTokens) {
                String[] andTokens = orToken.split(" AND ");
                List<Predicate> andPredicates = new ArrayList<>();
                
                for (String andToken : andTokens) {
                    andToken = andToken.trim();
                    boolean isNot = andToken.startsWith("NOT ");
                    if (isNot) {
                        andToken = andToken.substring(4).trim();
                    }
                    
                    String likePattern = "%" + andToken + "%";
                    Predicate p = cb.like(root.get("transactionReference"), likePattern);
                    
                    if (isNot) {
                        andPredicates.add(cb.not(p));
                    } else {
                        andPredicates.add(p);
                    }
                }
                orPredicates.add(cb.and(andPredicates.toArray(new Predicate[0])));
            }
            
            return cb.or(orPredicates.toArray(new Predicate[0]));
        };
    }
}
