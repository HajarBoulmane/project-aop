package net.hajar.aspect;

import java.io.IOException;
import java.util.logging.*;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class LoggingAspect {
    private Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    public LoggingAspect() throws IOException {
        logger.addHandler(new FileHandler("log.xml"));
        logger.setUseParentHandlers(false); // pas d'affichage console
    }

    @Pointcut("execution(* net.hajar.metier.MetierImpl.*(..))")
    public void pc1() {}

    @Around("pc1()")
    public Object journaliser(ProceedingJoinPoint pjp) throws Throwable {
        long t1 = System.currentTimeMillis();
        logger.info("Avant : " + pjp.getSignature());
        Object result = pjp.proceed();
        logger.info("Apres : " + pjp.getSignature());
        long t2 = System.currentTimeMillis();
        logger.info("Duree : " + (t2 - t1) + " ms");
        return result;
    }
}