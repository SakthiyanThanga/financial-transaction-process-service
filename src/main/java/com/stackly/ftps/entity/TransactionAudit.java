package com.stackly.ftps.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_audit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    private String transactionId;

    private String eventType;

    private String message;

    private LocalDateTime createdAt;

    @PrePersist
    public void created() {
        this.createdAt = LocalDateTime.now();
    }
}
