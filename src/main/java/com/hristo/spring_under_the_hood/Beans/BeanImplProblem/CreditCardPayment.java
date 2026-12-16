package com.hristo.spring_under_the_hood.Beans.BeanImplProblem;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//Fixes conflict by Primary or Qualifier by manually choosing prioritization of beans
@Primary
@Component
public class CreditCardPayment implements PaymentProcessor{

    @Override
    public void pay(double amount){
        System.out.println(amount + " paid.");
    }
}
