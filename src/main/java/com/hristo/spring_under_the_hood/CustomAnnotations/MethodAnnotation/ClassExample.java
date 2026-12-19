package com.hristo.spring_under_the_hood.CustomAnnotations.MethodAnnotation;



public class ClassExample {

    private final String name;
    private final String password;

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
