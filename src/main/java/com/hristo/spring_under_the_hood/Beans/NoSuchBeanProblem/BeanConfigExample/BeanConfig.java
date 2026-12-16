package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem.BeanConfigExample;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public AnotherDependency anotherDependency(){
        return new AnotherDependencyV1();
    }

    @Bean
    public NotificationServiceV2 notifyServiceV2(AnotherDependency anotherDependency){
        return new NotificationServiceV2(anotherDependency);
    }
}
