package com.course.demoAspect.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class UserLogAspects {
    
    @Before("execution(* com.course.demoAspect.service.UserService.*(..))")
    public void uerBeforeAdviceAll() {
        System.out.println("\n=====>>> Executing @Before advice on Pointcut forUserServiceRef for ALL");
    }
}
