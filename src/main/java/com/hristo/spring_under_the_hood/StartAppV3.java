package com.hristo.spring_under_the_hood;


import com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem.Order;
import com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem.OrderServiceV2;
import com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class StartAppV3 implements CommandLineRunner {
    private final OrderServiceV2 orderService;




    public StartAppV3(OrderServiceV2 orderService){
this.orderService = orderService;

    }
    @Override
    public void run(String... args){

        User user = new User("MyName", new BigDecimal("10.00"));
        Order order = new Order("Order1", new BigDecimal("10.00"));

        try {
            orderService.placeOrder(user, order);
            System.out.println("SUCCESSFUL TRANSACTIONSUCCESSFUL TRANSACTIONSUCCESSFUL TRANSACTIONSUCCESSFUL TRANSACTIONSUCCESSFUL TRANSACTION");
        }catch (Exception _){
            System.out.println("ORDER NOT SAVED — TRANSACTION ROLLED BACK!");

        }
    }
}
