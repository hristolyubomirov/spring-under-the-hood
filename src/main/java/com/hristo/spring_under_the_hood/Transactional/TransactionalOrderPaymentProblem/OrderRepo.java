package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {
}
