package com.coditas.loan_management_system.mapper;

import com.coditas.loan_management_system.dto.response.EMIScheduleResponseDTO;
import com.coditas.loan_management_system.model.EMISchedule;
import org.springframework.stereotype.Component;

@Component
public class EMIScheduleMapper {

    public static EMIScheduleResponseDTO toDto(EMISchedule emiSchedule){
        return EMIScheduleResponseDTO.builder()
                .id(emiSchedule.getId())
                .loanApplicationId(emiSchedule.getLoanApplication().getId())
                .emiStatus(emiSchedule.getEmiStatus())
                .dueDate(emiSchedule.getDueDate())
                .emiAmount(emiSchedule.getEmiAmount())
                .remainingAmount(emiSchedule.getRemainingAmount())
                .isFined(emiSchedule.getIsFined())
                .build();
    }
}
