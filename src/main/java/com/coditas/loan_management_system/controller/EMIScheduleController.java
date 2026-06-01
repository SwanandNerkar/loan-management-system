package com.coditas.loan_management_system.controller;

import com.coditas.loan_management_system.dto.ApiResponse;
import com.coditas.loan_management_system.dto.response.EMIScheduleResponseDTO;
import com.coditas.loan_management_system.service.EMIScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/emi-schedule")
@RequiredArgsConstructor
public class EMIScheduleController {

    private final EMIScheduleService emiScheduleService;

    @GetMapping("/emis")
    ResponseEntity<ApiResponse<List<EMIScheduleResponseDTO>>> getEMIs(){
        ApiResponse<List<EMIScheduleResponseDTO>> response = new ApiResponse<>(emiScheduleService.getEMIs());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
