package com.hristo.spring_under_the_hood.CustomAnnotations.LogExecutionTimeAnnotation;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogExecutionTimeAspect {

    @Around("@annotation(lte)")
    public Object logExecutionTime(ProceedingJoinPoint pjp, LogExecutionTime lte) throws Throwable {

        long time = System.currentTimeMillis();

        Object proceed = pjp.proceed();

        long timeExecution = System.currentTimeMillis() - time;

        System.out.println("Log Time execution: " + timeExecution + "ms");

        return proceed;
    }



}
