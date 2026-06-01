package com.coditas.loan_management_system.service.impl;

import com.coditas.loan_management_system.constants.EMIStatus;
import com.coditas.loan_management_system.constants.LoanApplicationStatus;
import com.coditas.loan_management_system.dto.request.LoanApplicationActionDTO;
import com.coditas.loan_management_system.dto.request.loanApplication.LoanApplicationRequestDTO;
import com.coditas.loan_management_system.exception.ExceptionMessages;
import com.coditas.loan_management_system.exception.InvalidActionException;
import com.coditas.loan_management_system.exception.LoanApplicationNotFoundException;
import com.coditas.loan_management_system.exception.UserNotFoundException;
import com.coditas.loan_management_system.mapper.LoanApplicationMapper;
import com.coditas.loan_management_system.model.EMISchedule;
import com.coditas.loan_management_system.model.LoanApplication;
import com.coditas.loan_management_system.model.User;
import com.coditas.loan_management_system.repository.EMIScheduleRepository;
import com.coditas.loan_management_system.repository.LoanApplicationRepository;
import com.coditas.loan_management_system.repository.UserRepository;
import com.coditas.loan_management_system.service.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private final UserRepository userRepository;
    private final LoanApplicationMapper loanApplicationMapper;
    private final LoanApplicationRepository loanApplicationRepository;
    private final EMIScheduleRepository emiScheduleRepository;

    @Override
    public String applyLoanApplication(LoanApplicationRequestDTO loanApplicationRequestDTO) {

        User user = userRepository.findById(loanApplicationRequestDTO.getUserId())
                .orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_BY_ID));

        try {

            LoanApplication loanApplication = loanApplicationMapper.toEntity(loanApplicationRequestDTO, user);

            loanApplicationRepository.save(loanApplication);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return "Applied for Loan Successfully of : "+loanApplicationRequestDTO.getLoanAmount();
    }

    /*
        if status is APPROVED then have to schedule those things
        considering loan is for 1 year then emi entries will be for next 12 months with due date
     */
    @Override
    public String actionOnLoanApplication(LoanApplicationActionDTO loanApplicationActionDTO) {

        LoanApplication loanApplication = loanApplicationRepository.findById((loanApplicationActionDTO.getLoanApplicationID()))
                .orElseThrow(() -> new LoanApplicationNotFoundException(ExceptionMessages.LOAN_APPLICATION_NOT_FOUND));

        if(loanApplicationActionDTO.getLoanApplicationStatus() == LoanApplicationStatus.PENDING)
            throw new InvalidActionException("Update Status to either APPROVED or REJECTED, can't to PENDING as it's already PENDING & come for review");

        try{
            loanApplication.setLoanApplicationStatus(loanApplicationActionDTO.getLoanApplicationStatus());
            loanApplicationRepository.save(loanApplication);

            if(loanApplicationActionDTO.getLoanApplicationStatus() == LoanApplicationStatus.APPROVED) {

                Double emiAmount = (double) (loanApplication.getLoanAmount() / 12d);
    //            Long month = 0L;
                for(int i=0; i<12; i++) {
                    EMISchedule emiSchedule = EMISchedule.builder()
                            .loanApplication(loanApplication)
                            .emiStatus(EMIStatus.UNPAID)
                            .dueDate(LocalDateTime.now().plusMonths(i).plusDays(1))
                            .emiAmount(emiAmount)
                            .remainingAmount(emiAmount)
                            .user(loanApplication.getUser())
                            .build();

                    emiScheduleRepository.save(emiSchedule);
                }
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Loan Application Status Updated Successfully";
    }
}
