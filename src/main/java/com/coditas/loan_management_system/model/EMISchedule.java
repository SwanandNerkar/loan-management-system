package com.coditas.loan_management_system.model;

import com.coditas.loan_management_system.constants.EMIStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "emi-schedule")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EMISchedule {

    @Id
    @Column(name = "emi_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "loan_application_id", nullable = false, updatable = false)
    private LoanApplication loanApplication;

    @Enumerated(EnumType.STRING)
    @Column(name = "emi_status")
    private EMIStatus emiStatus;

    @Column(name = "due_date", nullable = false, updatable = false)
    private LocalDateTime dueDate;

    @Column(name = "emi_amount", nullable = false, updatable = false)
    @Positive
    private Double emiAmount;

    @OneToMany(mappedBy = "emiSchedule")
    private List<Payment> payments;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User user;

    @Column(name = "remaining-amount", nullable = false)
    private Double remainingAmount;

    @Column(name = "is_fined")
    private Boolean isFined = false;
}
