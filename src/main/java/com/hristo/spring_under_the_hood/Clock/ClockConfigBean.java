package com.hristo.spring_under_the_hood.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class ClockConfigBean {

    @Bean
    public Clock clock(){
        return Clock.systemUTC();
    }

}
