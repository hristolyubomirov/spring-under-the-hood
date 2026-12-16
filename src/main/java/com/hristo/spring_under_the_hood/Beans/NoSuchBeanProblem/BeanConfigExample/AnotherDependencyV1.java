package com.hristo.spring_under_the_hood.Beans.NoSuchBeanProblem.BeanConfigExample;


//@Component
//@Primary
// Solved by @Component & Primary.
// Now solve by Config
public class AnotherDependencyV1 implements AnotherDependency{

    public void example(){
        System.out.println("Here from V1");
    }
}
