package com.coditas.loan_management_system.generator;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.id.enhanced.SequenceStyleGenerator;

import java.time.LocalDate;

public class PaymentReceiptIdGenerator extends SequenceStyleGenerator {

    /*
        FIXME : Specific formate of ID in sequence ( should be done optimally )
            - maintain in table ( length , not optimal , always need to call & update )
            - take previous data and find form it
            - count total number recorder + 1

        TODO : Check how to intercept between ID value generation
     */

    @Override
    public String generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object o) {

//        int random = (int) (Math.random() * 100000);
        long random = System.currentTimeMillis();
        String date = LocalDate.now().toString().replace("-","");
        Object value = super.generate(sharedSessionContractImplementor, o);

        return "LMS-PAYMENT-"+String.format("%06d" ,value)+"-"+date;
//        return "LMS-PAYMENT-"+random+"-"+date;

    }
}
