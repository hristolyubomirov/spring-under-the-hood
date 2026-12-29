package com.hristo.spring_under_the_hood.Clock;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
public class Item {

    public Item(){

    }
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    BigDecimal price;

    private Instant expirationTime;

}
