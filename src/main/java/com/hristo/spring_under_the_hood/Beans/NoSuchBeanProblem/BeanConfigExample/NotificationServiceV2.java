









package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem.BeanConfigExample;

public class NotificationServiceV2 {
    private final AnotherDependency anotherDependency;

    public NotificationServiceV2(AnotherDependency anotherDependency){
        this.anotherDependency = anotherDependency;
        System.out.println("Hello V2");
    }


}
