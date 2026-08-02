package com.smit.LearningInternalWorkingOfSpringBoot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class StripePaymentService implements PaymentService {
    public String pay(){
        return "Payment from Stripe Payment Service";
    }
}
