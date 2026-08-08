package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parsing_error_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParsingErrorLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "batch_id", length = 50, nullable = false)
    private String batchId;

    @Column(name = "row_num", nullable = false)
    private Integer rowNumber;

    @Column(name = "error_reason", length = 255, nullable = false)
    private String errorReason;

    @Column(name = "raw_data", columnDefinition = "TEXT")
    private String rawData;
}
