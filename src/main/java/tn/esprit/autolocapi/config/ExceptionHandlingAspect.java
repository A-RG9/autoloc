package tn.esprit.autolocapi.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = "execution(* tn.esprit.autolocapi.service..*(..))", throwing = "ex")
    public void handleException(JoinPoint jp, Exception ex) {
        System.out.println("Erreur dans " + jp.getSignature().getName()
                + " | Type : " + ex.getClass().getSimpleName()
                + " | Message : " + ex.getMessage());
    }
}
