package com.coditas.loan_management_system.controller;

import com.coditas.loan_management_system.dto.ApiResponse;
import com.coditas.loan_management_system.dto.request.LoanApplicationActionDTO;
import com.coditas.loan_management_system.dto.request.loanApplication.LoanApplicationRequestDTO;
import com.coditas.loan_management_system.service.LoanApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/loan-application")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    @PostMapping
    ResponseEntity<ApiResponse<String>> applyLoanApplication(@Valid @RequestBody LoanApplicationRequestDTO loanApplicationRequestDTO){
        ApiResponse<String> response = new ApiResponse<>(loanApplicationService.applyLoanApplication(loanApplicationRequestDTO));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /*
        TODO : either APPROVED or REJECTED with user id
            - put url mapping here, url end point we'll meaningful
     */
    @PutMapping
    ResponseEntity<ApiResponse<String>> actionOnLoanApplication(@Valid @RequestBody LoanApplicationActionDTO loanApplicationActionDTO){
        ApiResponse<String> response = new ApiResponse<>(loanApplicationService.actionOnLoanApplication(loanApplicationActionDTO));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
