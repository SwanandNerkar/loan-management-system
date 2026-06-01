package com.coditas.loan_management_system.service.impl;

import com.coditas.loan_management_system.constants.CustomerStatus;
import com.coditas.loan_management_system.dto.request.customer.CustomerRequestDTO;
import com.coditas.loan_management_system.mapper.UserMapper;
import com.coditas.loan_management_system.model.User;
import com.coditas.loan_management_system.repository.UserRepository;
import com.coditas.loan_management_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public String registerCustomer(CustomerRequestDTO customerRequestDTO) {
        try {
            User user = userMapper.toEntity(customerRequestDTO);
            user.setStatus(CustomerStatus.ACTIVE);

            userRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Customer created Successfully";
    }
}
