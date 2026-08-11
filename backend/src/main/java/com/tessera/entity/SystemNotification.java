package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "system_notifications", indexes = {
        @Index(name = "idx_user_created_at", columnList = "user_id, created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemNotification extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "message", length = 500)
    private String message;

    @Column(name = "is_read")
    private Boolean isRead;
}
