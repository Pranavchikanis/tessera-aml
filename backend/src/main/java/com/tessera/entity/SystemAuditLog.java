package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "system_audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "timestamp", nullable = false)
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "passwordHash"})
    private SystemUser user;

    @Column(name = "action_type", length = 50, nullable = false)
    private String actionType;

    @Column(name = "target_entity_type", length = 50, nullable = false)
    private String targetEntityType;

    @Column(name = "target_record_id", nullable = false)
    private Long targetRecordId;

    @Column(name = "payload_before", columnDefinition = "JSON")
    private String payloadBefore;

    @Column(name = "payload_after", columnDefinition = "JSON")
    private String payloadAfter;
}
