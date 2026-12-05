package net.hajar.spring_aop_tp.aspects;

import net.hajar.spring_aop_tp.service.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AuthorizationAspect {
    @Around("@annotation(secured)")
    public Object secure(ProceedingJoinPoint pjp, SecuredByAspect secured) throws Throwable {
        for (String role : secured.roles())
            if (SecurityContext.hasRole(role)) return pjp.proceed();
        throw new RuntimeException("Non autorise : " + pjp.getSignature());
    }
}