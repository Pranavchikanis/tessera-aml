package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bank_accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerProfile customer;

    @Column(name = "account_number", unique = true, nullable = false)
    private String accountNumber;

    @Column(name = "branch_code")
    private String branchCode;

    @Column(name = "account_type")
    private String accountType;

    @Column(name = "balance")
    private Double balance;
}
