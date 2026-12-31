package com.course.demoAspect.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    private Logger logger = Logger.getLogger(getClass().getName());


    @Before("execution(public void com.course.demoAspect.dao.AccountService.addAccount())")
    public void beforeAddAccountAdvice() {
        System.out.println("\n=====>>> Executing @Before advice on addAccount()");
    }

    @Before("execution(* com.course.demoAspect.dao.MembershipService.add*(..))")
    public void beforeAddAllMembershipService(JoinPoint joinPointOfMethod) {
        System.out.println("\n=====>>> Executing @Before advice on add*() on Membership");
    
        MethodSignature methodSignature =(MethodSignature) joinPointOfMethod.getSignature();
    
        System.out.println("\n=====>>> Parameters of the method used");
        for (String parameter : methodSignature.getParameterNames()){
            System.out.println("\n >> ["+parameter+"]");
        }
    }

    @AfterThrowing(
        pointcut = "execution(* com.course.demoAspect.dao.*.*(..))",
        throwing = "ex"
    )
    public void afterThrowingAdvice(JoinPoint joinPointOfMethod, Throwable ex) {
        MethodSignature methodSignature =(MethodSignature) joinPointOfMethod.getSignature();
        System.out.println("\n=====>>> Executing @AfterThrowing advice on "+methodSignature.getName()+" : Mensage ="+ex.getMessage());
    }

    @After("execution(* com.course.demoAspect.dao.*.*(..))")
    public void afterFinallyAdvice(JoinPoint joinPointOfMethod) {
        MethodSignature methodSignature =(MethodSignature) joinPointOfMethod.getSignature();
        System.out.println("\n=====>>> Executing @After(Finally) advice on "+methodSignature.getName());
    }

    @Before("execution(* com.course.demoAspect.dao.AccountService.add*(..))")
    public void beforeAddAllAnyParameter() {
        System.out.println("\n=====>>> Executing @Before advice on beforeAddAllAnyParameter");
    }

    @Around("execution(* com.course.demoAspect.dao.*.getFortune*(..))")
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

    // PointCuts

    @Pointcut("execution(* com.course.demoAspect.controller.*.*(..))")
    private void forControllerPackage() {}

    @Pointcut("execution(* com.course.demoAspect.service.*.*(..))")
    private void forServicePackage() {}

    @Pointcut("forControllerPackage() || forServicePackage()")
    private void forAppFlow() {}

    // Advices

    @Before("forAppFlow()")
    public void before(JoinPoint beforeJoinPoint) {

        String theMethod = beforeJoinPoint.getSignature().toShortString();
        logger.info("=====>> in @Before: calling method: " + theMethod);

        Object[] args = beforeJoinPoint.getArgs();

        for (Object tempArg : args) {
            logger.info("=====>> argument: " + tempArg);
        }

    }

    @AfterReturning(
            pointcut = "forAppFlow()",
            returning = "theResult")
    public void afterReturning(JoinPoint aftterJoinPoint, Object theResult) {
        String theMethod = aftterJoinPoint.getSignature().toShortString();
        logger.info("=====>> in @AfterReturning: from method: " + theMethod);

        logger.info("=====>> result: " + theResult);
    }
}