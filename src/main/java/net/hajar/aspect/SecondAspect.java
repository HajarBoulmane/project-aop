package net.hajar.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.Around;

@Aspect
public class SecondAspect {

    @Pointcut("execution(* net.hajar.test.Application.main(..))")
    public void pc1() {
    }

    @Around("pc1()")
    public Object around(ProceedingJoinPoint pjp)
            throws Throwable {

        System.out.println("Before main");

        Object result = pjp.proceed();

        System.out.println("After main");

        return result;
    }
}