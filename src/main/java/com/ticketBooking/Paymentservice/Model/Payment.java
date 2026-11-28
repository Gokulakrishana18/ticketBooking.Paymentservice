package com.ticketBooking.Paymentservice.Model;

import com.ticketBooking.Paymentservice.Model.Enum.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "payment",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"booking_id"})
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔑 Saga linkage
    @Column(name = "booking_id", nullable = false)
    private String bookingId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    // 💰 Money
    @Column(name = "amount", nullable = false)
    private Double amount;

    @Column(name = "currency", nullable = false)
    private String currency; // INR, USD, etc.

    // 🔁 Idempotency key (VERY IMPORTANT)
    @Column(name = "payment_intent_id", nullable = false, unique = true)
    private String paymentIntentId;

    // 🏦 External gateway reference
    @Column(name = "gateway_transaction_id")
    private String gatewayTransactionId;

    // 🔄 Payment state machine
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    // 🧠 Failure diagnosis
    private String failureReason;

    // ⏱ Auditing
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = PaymentStatus.INITIATED;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

