package com.hristo.spring_under_the_hood.Clock;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Service
public class SomeService {

    private final Clock clock;

    public SomeService(Clock clock){
        this.clock = clock;
    }

    public boolean isExpired(Item item){
        Instant now = Instant.now(clock);
        return item.getExpirationTime().isBefore(now);

    }
    public void purchase(Item item){
        if (!isExpired(item)){
            System.out.println("Purchased item");
        }else{
            System.out.println(String.format("Item Expired: \n Time now: " + Instant.now(clock) + "\n Item Expiration: " + item.getExpirationTime()));
        }

    }
}
