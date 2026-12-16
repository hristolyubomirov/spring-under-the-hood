package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentServiceV2 {

    public void payment(User user, BigDecimal amount){
        User buyer = user;
        buyer.setAmount(buyer.getAmount(),amount);
        System.out.println("PAYMENT MADE");
        System.out.println("New balance: " + buyer.getAmount());
    }
}
