package com.example.productorder.logger;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.productorder.controller.*.*(..))")
    public void before() {
        //System.out.println("");
    }
    @After("execution(* com.example.productorder.controller.*.*(..))")
    public void after() {
       // System.out.println("after method");
    }

}
