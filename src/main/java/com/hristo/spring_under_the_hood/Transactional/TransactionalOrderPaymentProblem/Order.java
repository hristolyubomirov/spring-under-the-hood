package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;

import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;


@Getter
@Entity
@Table(name="orders")
public class Order {

    protected Order(){

    }

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    String productName;
    BigDecimal price;
    public Order(String name, BigDecimal price){
        this.productName = name;
        this.price = price;
    }

}
