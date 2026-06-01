package com.coditas.loan_management_system.service.impl;

import com.coditas.loan_management_system.constants.EMIStatus;
import com.coditas.loan_management_system.constants.PaymentStatus;
import com.coditas.loan_management_system.dto.request.PaymentRequestDTO;
import com.coditas.loan_management_system.exception.*;
import com.coditas.loan_management_system.model.EMISchedule;
import com.coditas.loan_management_system.model.Payment;
import com.coditas.loan_management_system.model.PaymentReceipt;
import com.coditas.loan_management_system.repository.EMIScheduleRepository;
import com.coditas.loan_management_system.repository.PaymentReceiptRepository;
import com.coditas.loan_management_system.repository.PaymentRepository;
import com.coditas.loan_management_system.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final EMIScheduleRepository emiScheduleRepository;
    private final PaymentReceiptRepository paymentReceiptRepository;

    private final String uploadDir = "src/main/resources/";

    /*
        FIXME add penalty : when due date cross
            - should add penalty amount in remaining amount field by itself :
            - will cover in security part, when logged in check current emi schedule (get based on date, emi status) if any due add penalty of 2%

     */
    @Override
    @Transactional
    public String emiPayment(PaymentRequestDTO paymentRequestDTO) {

        EMISchedule emiSchedule = emiScheduleRepository.findById(paymentRequestDTO.getEmiEntryId())
                .orElseThrow(() -> new EMIEntryNotFoundException(ExceptionMessages.EMI_ENTRY_NOT_FOUND));

        if(emiSchedule.getEmiStatus() == EMIStatus.PAID)
            throw new EMIAlreadyPaidException(ExceptionMessages.EMI_ALREADY_PAID);

        try{

            Payment payment = Payment.builder()
                    .amount(paymentRequestDTO.getAmount())
                    .user(emiSchedule.getUser())
                    .paymentStatus(PaymentStatus.SUCCESS)
                    .transactionDate(LocalDateTime.now())
                    .emiSchedule(emiSchedule)
                    .build();

            Double remainingAmount = emiSchedule.getRemainingAmount();

            if(remainingAmount < payment.getAmount())
                throw new PayingMoreThanRemainingAmountException(ExceptionMessages.PAYMENT_AMOUNT_MORE_THAN_REMAINING_EMI_AMOUNT);

            paymentRepository.save(payment);

            if(remainingAmount.equals(payment.getAmount())){
                emiSchedule.setEmiStatus(EMIStatus.PAID);
                emiSchedule.setRemainingAmount(0D);
            }
            else{
                emiSchedule.setEmiStatus(EMIStatus.INCOMPLETE);
                emiSchedule.setRemainingAmount(remainingAmount - payment.getAmount());
            }

            // if successful then deduct remaining amount
            emiScheduleRepository.save(emiSchedule);
        }
        catch (PayingMoreThanRemainingAmountException e){
            throw e;
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Payment Done Successfully";
    }

    /*
        only when payment successful
     */
    @Override
    @Transactional
    public String uploadReceipt(MultipartFile multipartFile, Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new PaymentNotFoundException(ExceptionMessages.PAYMENT_NOT_FOUND));

        try {

            String fileName = multipartFile.getOriginalFilename();

            String yearDir = String.valueOf(LocalDate.now().getYear());
            String monthDir = String.valueOf(LocalDateTime.now().getMonth());
            String dayDir = String.valueOf(LocalDateTime.now().getDayOfMonth());

            Path path = Paths.get(uploadDir + "/" + yearDir + "/" + monthDir + "/" + dayDir, fileName);
            Files.createDirectories(path.getParent());
            Files.copy(multipartFile.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            PaymentReceipt paymentReceipt = PaymentReceipt.builder()
                    .paymentReceipt(String.valueOf(path.toAbsolutePath())).payment(payment).build();

            paymentReceiptRepository.save(paymentReceipt);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Receipt Uploaded Successfully";
    }
}
