package com.hristo.spring_under_the_hood.Beans.BeanScopeProblem;

import org.springframework.stereotype.Service;


@Service
public class ServiceA {
    private final BeanComponent beanComponent;

    public ServiceA(BeanComponent beanComponent){
        this.beanComponent = beanComponent;
    }
    public void execute(){
        beanComponent.execute();
    }
}
