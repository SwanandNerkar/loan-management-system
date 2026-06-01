package com.coditas.loan_management_system.dto.request;

import com.coditas.loan_management_system.constants.LoanApplicationStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LoanApplicationActionDTO {

    @NotNull
    @Positive
    private Long loanApplicationID;

    @NotNull
    @Enumerated(EnumType.STRING)
    private LoanApplicationStatus loanApplicationStatus;
}
