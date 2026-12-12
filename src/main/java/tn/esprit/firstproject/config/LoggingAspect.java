package tn.esprit.firstproject.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;


@Aspect
@Component
@Slf4j
public class LoggingAspect {

    private static final String SERVICE_POINTCUT = "execution(* tn.esprit.firstproject.service..*.*(..))";

    @Before(SERVICE_POINTCUT)
    public void logBefore(JoinPoint joinPoint) {
        log.info("[BEFORE] Appel de {} | parametres = {}",
                joinPoint.getSignature().toShortString(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @After(SERVICE_POINTCUT)
    public void logAfter(JoinPoint joinPoint) {
        log.info("[AFTER] Fin de l'execution de {}", joinPoint.getSignature().getName());
    }
}
