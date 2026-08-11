package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "investigation_cases", indexes = {
    @Index(name = "idx_case_status", columnList = "status, assigned_user_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvestigationCase extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_reference", length = 20, unique = true, nullable = false)
    private String caseReference;

    @Column(name = "title", length = 200, nullable = false)
    private String title;

    @Column(name = "status", length = 30, nullable = false)
    private String status; // NEW, UNDER_INVESTIGATION, PENDING_REVIEW, CLOSED

    @Column(name = "priority", length = 20, nullable = false)
    private String priority; // LOW, MEDIUM, HIGH, CRITICAL

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_user_id", nullable = false)
    private SystemUser assignedUser;

    @Column(name = "sar_approved_at")
    private LocalDateTime sarApprovedAt;

    @Column(name = "sar_hash", length = 64)
    private String sarHash;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @OneToMany(mappedBy = "investigationCase", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<CaseNote> notes = new ArrayList<>();

    @OneToMany(mappedBy = "investigationCase", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<CaseEvidence> evidences = new ArrayList<>();
}
