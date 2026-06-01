package com.coditas.loan_management_system.controller;

import com.coditas.loan_management_system.dto.ApiResponse;
import com.coditas.loan_management_system.dto.request.customer.CustomerRequestDTO;
import com.coditas.loan_management_system.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final UserService userService;

    @PostMapping
    ResponseEntity<ApiResponse<String>> registerCustomer(@Valid @RequestBody CustomerRequestDTO customerRequestDTO){
        ApiResponse<String> response = new ApiResponse<>(userService.registerCustomer(customerRequestDTO));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
