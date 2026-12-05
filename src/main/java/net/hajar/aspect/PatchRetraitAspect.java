package net.hajar.aspect;

import net.hajar.metier.MetierImpl;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

@Aspect
public class PatchRetraitAspect {
    @Pointcut("execution(* net.hajar.metier.MetierImpl.retirer(..))")
    public void pc1() {}

    @Around("pc1() && args(code, montant)")
    public Object patch(ProceedingJoinPoint pjp, Long code, double montant) throws Throwable {
        MetierImpl metier = (MetierImpl) pjp.getTarget();
        if (metier.consulter(code).getSolde() < montant)
            throw new RuntimeException("Solde insuffisant");
        return pjp.proceed();
    }
}