package com.hristo.spring_under_the_hood.Beans.BeanImplProblem;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentProcessor paymentProcessor;

    public PaymentService(PaymentProcessor paymentProcessor){
        this.paymentProcessor = paymentProcessor;
    }

    public void pay(double amount){
        paymentProcessor.pay(amount);
    }
}
