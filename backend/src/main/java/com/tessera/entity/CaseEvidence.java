package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "case_evidences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaseEvidence extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "case_id", nullable = false)
    private InvestigationCase investigationCase;

    @Column(name = "file_url", nullable = false, columnDefinition = "LONGTEXT")
    private String fileUrl;

    @Column(name = "description")
    private String description;

    @ManyToMany
    @JoinTable(
        name = "case_evidence_transactions",
        joinColumns = @JoinColumn(name = "evidence_id"),
        inverseJoinColumns = @JoinColumn(name = "transaction_id")
    )
    @Builder.Default
    private List<TransactionLog> taggedTransactions = new ArrayList<>();
}
