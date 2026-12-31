package com.course.demoAspect.aspect;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class UserAspects {
    
    // Pointcut's

    @Pointcut("execution(* com.course.demoAspect.service.UserService.*(..))")
    public void forUserServiceRef() {}

    @Pointcut("execution(* com.course.demoAspect.service.UserService.get*(..))")
    public void forUserServiceGetterRef() {}

    @Pointcut("execution(* com.course.demoAspect.service.UserService.set*(..))")
    public void forUserServiceSetterRef() {}

    // Adviceds

    @Before("forUserServiceRef() && !forUserServiceSetterRef()")
    public void uerBeforeAdvice() {
        System.out.println("\n=====>>> Executing @Before advice on Pointcut forUserServiceRef");
    }

    @AfterReturning("forUserServiceRef() && !(forUserServiceGetterRef() || forUserServiceSetterRef())")
    public void uerAfterRuturningAdvice() {
        System.out.println("\n=====>>> Executing @AfterReturning advice on Pointcut forUserServiceRef");
    }
}
