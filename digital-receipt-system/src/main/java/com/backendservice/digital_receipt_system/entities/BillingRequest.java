package com.backendservice.digital_receipt_system.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "billing_requests",
 indexes = {
   @Index(columnList = "gstin,status"),
   @Index(columnList = "customer_id,status")
 })
@Data
public class BillingRequest {

    @Id
    @GeneratedValue
    private Long id;

    private Long customerId;
    private String gstin;

    private BigDecimal totalAmount;
    private BigDecimal gstAmount;
    private BigDecimal grandTotal;

    private Instant createdAt;
    private Instant expiresAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status { PENDING, APPROVED, REJECTED, EXPIRED }

    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
        this.expiresAt = createdAt.plus(30, ChronoUnit.MINUTES);
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
