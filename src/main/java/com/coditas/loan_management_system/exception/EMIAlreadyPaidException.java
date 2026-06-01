package com.coditas.loan_management_system.exception;

public class EMIAlreadyPaidException extends RuntimeException {
    public EMIAlreadyPaidException(String message) {
        super(message);
    }
}
