package com.coditas.loan_management_system.service;

import com.coditas.loan_management_system.dto.request.customer.CustomerRequestDTO;
import jakarta.validation.Valid;

public interface UserService {
    String registerCustomer(@Valid CustomerRequestDTO customerRequestDTO);
}
