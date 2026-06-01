package com.coditas.loan_management_system.service;

import com.coditas.loan_management_system.dto.ErrorResponse;
import com.coditas.loan_management_system.dto.request.LoanApplicationActionDTO;
import com.coditas.loan_management_system.dto.request.loanApplication.LoanApplicationRequestDTO;
import jakarta.validation.Valid;

public interface LoanApplicationService {
    String applyLoanApplication(@Valid LoanApplicationRequestDTO loanApplicationRequestDTO);

    String actionOnLoanApplication(@Valid LoanApplicationActionDTO loanApplicationActionDTO);
}
