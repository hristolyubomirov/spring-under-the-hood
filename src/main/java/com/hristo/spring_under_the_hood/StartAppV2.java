package com.hristo.spring_under_the_hood;

import com.hristo.spring_under_the_hood.Beans.BeanScopeProblem.ServiceA;
import com.hristo.spring_under_the_hood.Beans.BeanScopeProblem.ServiceB;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartAppV2 implements CommandLineRunner {
    private final ServiceA sA;
    private final ServiceB sB;

    public StartAppV2(ServiceA sA, ServiceB sB){
        this.sA = sA;
        this.sB = sB;
    }
    @Override
    public void run(String... args){
        sA.execute();
        sB.execute();
    }
}
