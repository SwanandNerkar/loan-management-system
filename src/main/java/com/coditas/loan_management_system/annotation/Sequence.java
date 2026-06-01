package com.coditas.loan_management_system.annotation;

import com.coditas.loan_management_system.generator.PaymentReceiptIdGenerator;
import org.hibernate.annotations.IdGeneratorType;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@IdGeneratorType(value = PaymentReceiptIdGenerator.class)
@Target({METHOD, FIELD})
@Retention(RUNTIME)
public @interface Sequence {

    String name() default "payment_receipt_sequence";
}
