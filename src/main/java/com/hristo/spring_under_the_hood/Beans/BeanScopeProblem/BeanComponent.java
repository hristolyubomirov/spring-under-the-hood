package com.hristo.spring_under_the_hood.Beans.BeanScopeProblem;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class BeanComponent {
    public BeanComponent(){
        System.out.println("Created bean: " + this);
    }


    public void execute(){
        System.out.println("Execute " + this);
    }

}
