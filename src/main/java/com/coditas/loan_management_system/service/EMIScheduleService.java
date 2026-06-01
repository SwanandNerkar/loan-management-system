package com.coditas.loan_management_system.service;

import com.coditas.loan_management_system.dto.response.EMIScheduleResponseDTO;

import java.util.List;

public interface EMIScheduleService {
    List<EMIScheduleResponseDTO> getEMIs();
}
