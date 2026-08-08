package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "entity_match_candidates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntityMatchCandidate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_profile_id", nullable = false)
    private CustomerProfile sourceProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_profile_id", nullable = false)
    private CustomerProfile targetProfile;

    @Column(name = "match_score", nullable = false)
    private Integer matchScore;

    @Column(name = "status", length = 20, nullable = false)
    private String status; // PENDING, APPROVED, REJECTED
}
