package com.hristo.spring_under_the_hood.Beans.BeanLifecycleProblem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartApp implements CommandLineRunner{
    private final DatabaseService databaseService;

    public StartApp(DatabaseService databaseService){
        this.databaseService = databaseService;

    }

        @Override
    public void run(String... args){
        databaseService.connect();
            System.out.println("Start of App");
        }


}
