package com.coditas.loan_management_system.service;

import com.coditas.loan_management_system.dto.request.PaymentRequestDTO;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

public interface PaymentService {
    String emiPayment(@Valid PaymentRequestDTO paymentRequestDTO);

    String uploadReceipt(MultipartFile multipartFile, Long paymentId);
}
