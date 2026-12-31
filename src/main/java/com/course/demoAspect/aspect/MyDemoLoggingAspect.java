package com.course.demoAspect.aspect;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    @Before("execution(public void com.course.demoAspect.service.AccountService.addAccount())")
    public void beforeAddAccountAdvice() {
        System.out.println("\n=====>>> Executing @Before advice on addAccount()");
    }

    @Before("execution(public int com.course.demoAspect.service.MembershipService.add*())")
    public void beforeAddAll() {
        System.out.println("\n=====>>> Executing @Before advice on add*()");
    }

    //@Before("execution(* * add*(*))")
    //public void beforeAddAllOneParameter() {
    //    System.out.println("\n=====>>> Executing @Before advice on beforeAddAllOneParameter");
    //}

    //@Before("execution(public * add*(..))")
    @Before("execution(* com.course.demoAspect.service.AccountService.add*(..))")
    public void beforeAddAllAnyParameter() {
        System.out.println("\n=====>>> Executing @Before advice on beforeAddAllAnyParameter");
    }

    @Pointcut("execution(* com.course.demoAspect.service.UserService.*(..))" )
    public void forUserServiceRef() {}

    @Pointcut("execution(* com.course.demoAspect.service.UserService.get*(..))" )
    public void forUserServiceGetterRef() {}

    @Pointcut("execution(* com.course.demoAspect.service.UserService.set*(..))" )
    public void forUserServiceSetterRef() {}

    @Before("forUserServiceRef() && !forUserServiceSetterRef()")
    public void uerBeforeAdvice() {
        System.out.println("\n=====>>> Executing @Before advice on Pointcut forUserServiceRef");
    }

    @AfterReturning("forUserServiceRef() && !(forUserServiceGetterRef() || forUserServiceSetterRef())")
    public void uerAfterRuturningAdvice() {
        System.out.println("\n=====>>> Executing @AfterReturning advice on Pointcut forUserServiceRef");
    }
}
