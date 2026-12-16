package com.hristo.spring_under_the_hood.Beans.BeanImplProblem;

import org.springframework.stereotype.Component;

@Component
public class PaypalPayment implements PaymentProcessor{
    @Override
    public void pay(double amount){
        System.out.println("Paypal payment " + amount );
    }
}
