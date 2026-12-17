package com.hristo.spring_under_the_hood.CustomAnnotations.MethodAnnotation;


import java.math.BigDecimal;

public class ClassExample {

    private String name;
    private String password;

    public ClassExample(String name, String password){
        this.name = name;
        this.password=password;
    }

    @RunNow
    public String getName(){
        return this.name;
    }

    public String getPassword(){
        return this.password;
    }

}
