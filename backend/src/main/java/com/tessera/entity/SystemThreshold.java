package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "system_thresholds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemThreshold extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "threshold_name", length = 50, unique = true, nullable = false)
    private String thresholdName;

    @Column(name = "threshold_value", precision = 15, scale = 2, nullable = false)
    private BigDecimal thresholdValue;

    @Column(name = "description", length = 255)
    private String description;
}
