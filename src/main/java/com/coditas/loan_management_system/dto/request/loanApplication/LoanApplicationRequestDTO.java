package com.coditas.loan_management_system.dto.request.loanApplication;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LoanApplicationRequestDTO {

    @NotNull
    @Positive
    private Long userId;

    @NotNull
    @Positive
    private Long loanAmount;

    @NotBlank
    private String reason;
}
