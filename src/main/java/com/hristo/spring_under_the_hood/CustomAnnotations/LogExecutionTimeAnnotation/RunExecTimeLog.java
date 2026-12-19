package com.hristo.spring_under_the_hood.CustomAnnotations.LogExecutionTimeAnnotation;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RunExecTimeLog implements CommandLineRunner {

    private final MyService myservice;

    public RunExecTimeLog(MyService myservice){
        this.myservice = myservice;
    }

    @Override
    public void run(String... args) throws InterruptedException {
        myservice.execute();
    }
}
