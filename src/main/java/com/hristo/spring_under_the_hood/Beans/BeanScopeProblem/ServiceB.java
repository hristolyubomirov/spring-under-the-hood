package com.hristo.spring_under_the_hood.Beans.BeanScopeProblem;

import org.springframework.stereotype.Service;

@Service
public class ServiceB {
    private final BeanComponent beanComponent;

    public ServiceB(BeanComponent beanComponent){
        this.beanComponent = beanComponent;
    }
    public void execute(){
        beanComponent.execute();
    }
}

