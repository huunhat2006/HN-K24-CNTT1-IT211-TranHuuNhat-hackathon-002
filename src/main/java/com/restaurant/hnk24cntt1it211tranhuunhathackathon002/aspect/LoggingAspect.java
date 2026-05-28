package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.restaurant.hnk24cntt1it211tranhuunhathackathon002.service.GamingGearService.create*(..)) || " +
            "execution(* com.restaurant.hnk24cntt1it211tranhuunhathackathon002.service.GamingGearService.update*(..))")
    public void logPointcut() {
    }

    @Before("logPointcut()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        System.out.println("Method Name: " + joinPoint.getSignature().getName());
    }
}