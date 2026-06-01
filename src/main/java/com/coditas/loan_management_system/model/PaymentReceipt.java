package com.coditas.loan_management_system.model;

import com.coditas.loan_management_system.annotation.Sequence;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.IdGeneratorType;
import org.hibernate.annotations.Parameter;

@Entity
@Table(name = "payment-receipt")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentReceipt {

    @Id
    @Sequence
    private String id;

    @Column(name = "payment_receipt", nullable = false)
    private String paymentReceipt;

    @OneToOne
    @JoinColumn(name = "payment_id")
    private Payment payment;
}
