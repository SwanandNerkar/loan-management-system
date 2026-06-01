package com.coditas.loan_management_system.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaymentRequestDTO {

    @NotNull
    @Positive
    private Long emiEntryId;

    @NotNull
    @Positive
    private Double amount;
}
