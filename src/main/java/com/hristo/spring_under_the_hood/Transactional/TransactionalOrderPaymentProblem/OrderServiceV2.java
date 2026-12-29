package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceV2 {
    private final OrderRepo orderRepo;
    private final PaymentServiceV2 paymentService;


public OrderServiceV2(PaymentServiceV2 paymentService,OrderRepo orderRepo){
    this.paymentService = paymentService;
    this.orderRepo = orderRepo;

}

    public void saveOrder(Order order){
        orderRepo.save(order);
        System.out.println("ORDER SAVED");
    }

    /*
    @Transactional(readonly=true)
    @Transactional(propagation = Propagation.REQUIRED)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Transactional(propagation = Propagation.NESTED)
    @Transactional(propagation = Propagation.SUPPORT)
    NOT_SUPPORTED
    MANDATORY
    NEVER
     */
    @Transactional
    public void placeOrder(User user, Order order) {
        saveOrder(order);
        paymentService.payment(user,order.getPrice());
    }
}
