package tn.esprit.autoloc.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class Logging {

    @Before("execution(* tn.esprit.autoloc.services.ReservationServiceImpl.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed : " + name );
    }
    @After("execution(* tn.esprit.autoloc.services.ReservationServiceImpl.*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed : " + name );
    }
    @AfterThrowing("execution(* tn.esprit.autoloc.services.ReservationServiceImpl.*(..))")
    public void logMethodExitWithException(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed WithException : " + name );
    }
    @AfterReturning("execution(* tn.esprit.autoloc.services.ReservationServiceImpl.*(..))")
    public void logMethodExitWithReturning(JoinPoint joinPoint) {
        String name = joinPoint.getSignature().getName();
        System.out.println("Method executed with returning: " + name );
    }

}
