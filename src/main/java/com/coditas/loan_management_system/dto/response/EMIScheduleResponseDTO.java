package com.coditas.loan_management_system.dto.response;

import com.coditas.loan_management_system.constants.EMIStatus;
import com.coditas.loan_management_system.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class EMIScheduleResponseDTO {

    private Long id;

    private Long loanApplicationId;

    private EMIStatus emiStatus;

    private LocalDateTime dueDate;

    private Double emiAmount;

    private Double remainingAmount;

    private Boolean isFined;
}
