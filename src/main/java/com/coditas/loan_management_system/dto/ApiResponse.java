package com.coditas.loan_management_system.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiResponse<T> {

    private T data;
    private ErrorResponse error;

    public ApiResponse(T data) {
        this.data = data;
    }

    public ApiResponse(ErrorResponse error) {
        this.error = error;
    }
}
