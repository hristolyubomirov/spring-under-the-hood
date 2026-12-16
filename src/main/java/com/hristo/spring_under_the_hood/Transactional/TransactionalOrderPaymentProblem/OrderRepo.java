package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;


import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order,Long> {
}
