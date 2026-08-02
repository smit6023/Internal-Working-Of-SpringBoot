package com.smit.LearningInternalWorkingOfSpringBoot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class RazorPayPaymentService implements PaymentService {
    public String pay(){
        return "Payment from RazorPay Payment Service";
    }
}
