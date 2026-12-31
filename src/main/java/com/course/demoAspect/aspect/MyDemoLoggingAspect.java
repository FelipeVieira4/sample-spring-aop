package com.course.demoAspect.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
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

    @Around("execution(* com.course.demoAspect.service.*.getFortune*(..))")
    public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{
        String metodo = proceedingJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @Around on " + metodo);

        long begin = System.currentTimeMillis();

        Object result=null;
        try {   // Tratar erros de Exception
            result = proceedingJoinPoint.proceed();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());

            //result = "Major accident! But no worries, your private AOP helicopter is on the way!";
            throw ex;
        }
        
        long end = System.currentTimeMillis();

        long duration = end - begin;
        System.out.println("\n=====> Duração: " + duration / 1000.0 + " secs");

        return result;
    }
}