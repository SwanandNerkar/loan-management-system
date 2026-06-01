package com.coditas.loan_management_system.dto.request.customer;

import com.coditas.loan_management_system.constants.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CustomerRequestDTO {

    @NotBlank
    @Size(min = 1, max = 50, message = "Customer name should be greater than 2 and less than 50 character")
    private String name;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Role role;

    @Min(value = 18, message = "Customer must have age greater than 17")
    @NotNull
    private Integer age;
}
