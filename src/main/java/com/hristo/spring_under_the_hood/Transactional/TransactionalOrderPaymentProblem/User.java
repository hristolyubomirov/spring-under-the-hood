package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;


import jakarta.persistence.*;

import java.math.BigDecimal;


@Entity
@Table(name="user_table")
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long uid;
    String name;
    BigDecimal amount;
    // User -> payment -> Order
public User(String name,BigDecimal amount){
    this.name = name;
    this.amount = amount;

}

protected User(){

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
