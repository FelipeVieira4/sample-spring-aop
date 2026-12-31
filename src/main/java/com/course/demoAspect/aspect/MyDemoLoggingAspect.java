package com.course.demoAspect.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    @Before("execution(public void com.course.demoAspect.service.AccountService.addAccount())")
    public void beforeAddAccountAdvice() {
        System.out.println("\n=====>>> Executing @Before advice on addAccount()");
    }

    @Before("execution(* com.course.demoAspect.service.MembershipService.add*(..))")
    public void beforeAddAllMembershipService(JoinPoint joinPointOfMethod) {
        System.out.println("\n=====>>> Executing @Before advice on add*() on Membership");
    
        MethodSignature methodSignature =(MethodSignature) joinPointOfMethod.getSignature();
    
        System.out.println("\n=====>>> Parameters of the method used");
        for (String parameter : methodSignature.getParameterNames()){
            System.out.println("\n >> ["+parameter+"]");
        }
    }

    @AfterThrowing(
        pointcut = "execution(* com.course.demoAspect.service.*.*(..))",
        throwing = "ex"
    )
    public void afterThrowingAdvice(JoinPoint joinPointOfMethod, Throwable ex) {
        MethodSignature methodSignature =(MethodSignature) joinPointOfMethod.getSignature();
        System.out.println("\n=====>>> Executing @AfterThrowing advice on "+methodSignature.getName()+" : Mensage ="+ex.getMessage());
    }

    @After("execution(* com.course.demoAspect.service.*.*(..))")
    public void afterFinallyAdvice(JoinPoint joinPointOfMethod) {
        MethodSignature methodSignature =(MethodSignature) joinPointOfMethod.getSignature();
        System.out.println("\n=====>>> Executing @After(Finally) advice on "+methodSignature.getName());
    }

    @Before("execution(* com.course.demoAspect.service.AccountService.add*(..))")
    public void beforeAddAllAnyParameter() {
        System.out.println("\n=====>>> Executing @Before advice on beforeAddAllAnyParameter");
    }
}