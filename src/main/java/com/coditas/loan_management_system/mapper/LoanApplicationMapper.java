package com.coditas.loan_management_system.mapper;

import com.coditas.loan_management_system.constants.LoanApplicationStatus;
import com.coditas.loan_management_system.dto.request.loanApplication.LoanApplicationRequestDTO;
import com.coditas.loan_management_system.model.LoanApplication;
import com.coditas.loan_management_system.model.User;
import org.springframework.stereotype.Component;

@Component
public class LoanApplicationMapper {

    public LoanApplication toEntity(LoanApplicationRequestDTO loanApplicationRequestDTO, User user){

        return LoanApplication.builder()
                .user(user)
                .loanApplicationStatus(LoanApplicationStatus.PENDING)
                .loanAmount(loanApplicationRequestDTO.getLoanAmount())
                .reason(loanApplicationRequestDTO.getReason())
                .build();
    }
}
