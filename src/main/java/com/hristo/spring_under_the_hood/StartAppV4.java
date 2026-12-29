package com.hristo.spring_under_the_hood;


import com.hristo.spring_under_the_hood.Clock.Item;
import com.hristo.spring_under_the_hood.Clock.SomeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Duration;

@Component
public class StartAppV4 implements CommandLineRunner {

    //private final Item item;
    private final Clock clock;
    private final SomeService someService;

    public StartAppV4(SomeService someService, Clock clock){
       // this.item = item;
        this.clock = clock;
        this.someService = someService;
    }

    @Override
    public void run(String... args){
        Item item1 = new Item();
        item1.setExpirationTime(clock.instant().plus(Duration.ofMinutes(-1)));
        boolean expired = someService.isExpired(item1);
        System.out.println(expired + " Is this expired?");
        someService.purchase(item1);
    }
}
