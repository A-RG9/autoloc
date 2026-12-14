package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autolocapi.service..*(..))")
    public Object measureTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.proceed();
        long duration = System.currentTimeMillis() - start;

        log.info("{} exécutée en {} ms", pjp.getSignature().getName(), duration);
        if (duration > 1000) {
            log.warn("Temps > 1000 ms pour {} : {} ms", pjp.getSignature().getName(), duration);
        }
        return result;
    }
}
