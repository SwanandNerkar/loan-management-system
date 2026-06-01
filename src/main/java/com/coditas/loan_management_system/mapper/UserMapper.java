package com.coditas.loan_management_system.mapper;

import com.coditas.loan_management_system.dto.request.customer.CustomerRequestDTO;
import com.coditas.loan_management_system.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(CustomerRequestDTO customerRequestDTO){
        return User.builder()
                .name(customerRequestDTO.getName())
                .role(customerRequestDTO.getRole())
                .age(customerRequestDTO.getAge())
                .build();
    }
}
