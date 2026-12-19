package com.hristo.spring_under_the_hood.CustomAnnotations.LogExecutionTimeAnnotation;


import org.springframework.stereotype.Component;

@Component
public class MyService {

    @LogExecutionTime
    public void execute() throws InterruptedException {
        Thread.sleep(2000);

        System.out.println("Executed service method");
    }

}
