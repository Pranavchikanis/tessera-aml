package com.tessera.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_logs", indexes = {
    @Index(name = "idx_tx_sender_time", columnList = "sender_account_id, tx_timestamp"),
    @Index(name = "idx_tx_receiver_time", columnList = "receiver_account_id, tx_timestamp"),
    @Index(name = "idx_tx_amount_time", columnList = "amount, tx_timestamp")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_reference", length = 100, unique = true, nullable = false)
    private String transactionReference;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_account_id", nullable = false)
    private BankAccount senderAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_account_id", nullable = false)
    private BankAccount receiverAccount;

    @Column(name = "amount", precision = 15, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "tx_timestamp", nullable = false)
    private LocalDateTime txTimestamp;

    @Column(name = "ingestion_batch_id", length = 50, nullable = false)
    private String ingestionBatchId;
}
