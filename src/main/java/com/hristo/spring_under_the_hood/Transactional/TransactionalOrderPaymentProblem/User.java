package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;


public class User {
    String name;
    BigDecimal amount;
    // User -> payment -> Order
public User(String name,BigDecimal amount){
    this.name = name;
    this.amount = amount;

}
    public BigDecimal getAmount(){
        return amount;
    }
    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setAmount(BigDecimal amount,BigDecimal purchaseAmount){

    if(amount.compareTo(purchaseAmount) <0)
            throw new IllegalArgumentException("Not enough to buy.");

        this.amount = amount.subtract(purchaseAmount);
    }
}
