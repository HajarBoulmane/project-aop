package net.hajar.aspect;


import java.util.Scanner;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class SecurityAspect {
    @Pointcut("execution(* net.hajar.test.Application.start(..))")
    public void startApplication() {}

    @Around("startApplication()")
    public void authentifier(ProceedingJoinPoint pjp) throws Throwable {
        Scanner sc = new Scanner(System.in);
        System.out.print("Username : ");
        String user = sc.next();
        System.out.print("Password : ");
        String pass = sc.next();
        if (user.equals("root") && pass.equals("1234")) pjp.proceed();
        else System.out.println("Access denied");
    }
}