package com.coditas.loan_management_system.exception;

public class PayingMoreThanRemainingAmountException extends RuntimeException {
    public PayingMoreThanRemainingAmountException(String message) {
        super(message);
    }
}
