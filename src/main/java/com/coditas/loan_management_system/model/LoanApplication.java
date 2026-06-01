package com.coditas.loan_management_system.model;

import com.coditas.loan_management_system.constants.LoanApplicationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "loan-applications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanApplication {

    @Id
    @Column(name = "application_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "loan_applicaion_status")
    private LoanApplicationStatus loanApplicationStatus;

    @Column(name = "loan_amount", nullable = false)
    @Positive
    private Long loanAmount;

    @Column(nullable = false)
    private String reason;

    @OneToMany(mappedBy = "loanApplication")
    private List<EMISchedule> emiEntries;
}
