package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem.BeanConfigExample;

import org.springframework.stereotype.Component;

@Component
public class AnotherDependencyV2 implements AnotherDependency{

    public void example(){
        System.out.println("Here from V2");
    }
}
