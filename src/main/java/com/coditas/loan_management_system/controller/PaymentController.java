package com.coditas.loan_management_system.controller;

import com.coditas.loan_management_system.dto.ApiResponse;
import com.coditas.loan_management_system.dto.request.PaymentRequestDTO;
import com.coditas.loan_management_system.dto.request.loanApplication.LoanApplicationRequestDTO;
import com.coditas.loan_management_system.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/v1/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    ResponseEntity<ApiResponse<String>> emiPayment(@Valid @RequestBody PaymentRequestDTO paymentRequestDTO){
        ApiResponse<String> response = new ApiResponse<>(paymentService.emiPayment(paymentRequestDTO));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/upload-payment-receipt/{paymentId}")
    ResponseEntity<ApiResponse<String>> uploadReceipt(@RequestParam("file") MultipartFile multipartFile, @PathVariable Long paymentId){
        ApiResponse<String> response = new ApiResponse<>(paymentService.uploadReceipt(multipartFile, paymentId));
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
