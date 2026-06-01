package com.coditas.loan_management_system.service.impl;

import com.coditas.loan_management_system.constants.EMIStatus;
import com.coditas.loan_management_system.dto.response.EMIScheduleResponseDTO;
import com.coditas.loan_management_system.exception.ExceptionMessages;
import com.coditas.loan_management_system.exception.UserNotFoundException;
import com.coditas.loan_management_system.mapper.EMIScheduleMapper;
import com.coditas.loan_management_system.model.EMISchedule;
import com.coditas.loan_management_system.model.User;
import com.coditas.loan_management_system.repository.EMIScheduleRepository;
import com.coditas.loan_management_system.repository.UserRepository;
import com.coditas.loan_management_system.service.EMIScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EMIScheduleServiceImpl implements EMIScheduleService {

    private final EMIScheduleRepository emiScheduleRepository;
    private final UserRepository userRepository;

    /*
        While fetching all the emi entries & show,
        find entries with passing current LocalDateTime,
     */
    @Override
    public List<EMIScheduleResponseDTO> getEMIs() {

        Long customerId = 2L;
        List<EMISchedule> emiEntries = new ArrayList<>();
        try{

            User user = userRepository.findById(customerId)
                    .orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_BY_ID));

            emiEntries = emiScheduleRepository.findByEmiStatusNotAndDueDateLessThanAndIsFined(EMIStatus.PAID, LocalDateTime.now(), false);

            List<EMISchedule> dueEMIs = new ArrayList<>();
            for(EMISchedule emi : emiEntries){
                emi.setIsFined(true);
                emi.setRemainingAmount(emi.getRemainingAmount() + (emi.getRemainingAmount() * 2 / 100));
                dueEMIs.add(emi);
            }

            emiScheduleRepository.saveAll(dueEMIs);

            // 2 % penalty on them ( 2 % on remaining money as it can be incomplete paid )
//            emiEntries = emiEntries.stream()
//                    .map(emi -> emi.getRemainingAmount() + emi.getRemainingAmount() * 2 / 100)
//                    .toList();

            emiEntries = emiScheduleRepository.findALLByUser(user)
                    .orElse(null);

            if(emiEntries == null) return null;

            return emiEntries.stream()
                    .map(EMIScheduleMapper::toDto).toList();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
