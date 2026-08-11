package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "customer_profiles", indexes = {
        @Index(name = "idx_customer_name", columnList = "last_name, first_name"),
        @Index(name = "idx_customer_phone", columnList = "phone_number"),
        @Index(name = "idx_resolution_queue", columnList = "is_golden_record, resolution_processed")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE customer_profiles SET is_deleted = true WHERE id=?")
@SQLRestriction("is_deleted = false")
public class CustomerProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "national_id", length = 50, unique = true)
    private String nationalId;

    @Column(name = "first_name", length = 100, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "physical_address", length = 255)
    private String physicalAddress;

    @Column(name = "is_golden_record", nullable = false)
    @Builder.Default
    private Boolean isGoldenRecord = true;

    @Column(name = "is_deleted", nullable = false)
    @Builder.Default
    private Boolean isDeleted = false;

    @Column(name = "resolution_processed", nullable = false)
    @Builder.Default
    private Boolean resolutionProcessed = false;
}
