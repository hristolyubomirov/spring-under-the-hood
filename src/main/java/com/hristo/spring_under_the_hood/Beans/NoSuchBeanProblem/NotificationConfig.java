package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationConfig {
    @Bean
    public NotificationService sendBean(){
        System.out.println("Hello V1");
        return new NotificationService();

    }
}
