package tn.esprit.firstproject.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.firstproject.service..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            String methode = joinPoint.getSignature().toShortString();
            if (duree > SEUIL_MS) {
                log.warn("[PERF] METHODE LENTE : {} a pris {} ms (seuil {} ms)", methode, duree, SEUIL_MS);
            } else {
                log.info("[PERF] {} a pris {} ms", methode, duree);
            }
        }
    }
}
