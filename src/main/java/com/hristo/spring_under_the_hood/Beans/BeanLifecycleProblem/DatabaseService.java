package com.hristo.spring_under_the_hood.Beans.BeanLifecycleProblem;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class DatabaseService {


    @PostConstruct
    public void displayMessagePostConstruct(){
        System.out.println("Initialized db");
    }

    @PreDestroy
    public void displayMessagePreDestroy(){
        System.out.println("Pre destroy db");
    }

    public void connect(){
        System.out.println("Database connect");
    }


}
