package net.hajar.spring_aop_tp.aspects;

import java.util.logging.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogAspect {
    private Logger logger = Logger.getLogger(LogAspect.class.getName());

    @Around("@annotation(net.hajar.aspects.Log)")
    public Object log(ProceedingJoinPoint pjp) throws Throwable {
        long t1 = System.currentTimeMillis();
        logger.info("Before " + pjp.getSignature());
        Object result = pjp.proceed();
        long t2 = System.currentTimeMillis();
        logger.info("After " + pjp.getSignature() + " : " + (t2 - t1) + " ms");
        return result;
    }
}