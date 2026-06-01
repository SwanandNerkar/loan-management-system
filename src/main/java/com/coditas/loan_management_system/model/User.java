package com.coditas.loan_management_system.model;

import com.coditas.loan_management_system.constants.CustomerStatus;
import com.coditas.loan_management_system.constants.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String name;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Role role;

    @Positive
    @Min(18L)
    @Column(columnDefinition = "INT CHECK (age >= 18)", nullable = false)
    private Integer age;

    @OneToMany(mappedBy = "user",
        cascade = {
                CascadeType.DETACH, CascadeType.MERGE,
                CascadeType.PERSIST, CascadeType.REFRESH
        }
    )
    private List<LoanApplication> loanApplications;

    @Enumerated(EnumType.STRING)
    private CustomerStatus status;

    @OneToMany(mappedBy = "user")
    private List<EMISchedule> emiSchedules;

    @OneToMany(mappedBy = "user")
    private List<Payment> payments;
}
