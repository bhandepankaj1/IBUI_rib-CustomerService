package com.icici.spring.logging;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class BankAccountLoggingAspect {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @Pointcut("within(@org.springframework.stereotype.Repository *)"
            + " || within(@org.springframework.stereotype.Service *)"
            + " || within(@org.springframework.web.bind.annotation.RestController *)")
    public void springBeanPointcut() {
    }

    @Pointcut("within(com.icici.spring.controller.*)")
    public void controllerPointcut() {
    }

    @Around("controllerPointcut() && springBeanPointcut()")
    public Object logAroundAPI(ProceedingJoinPoint joinPoint) throws Throwable {

        try {
            long startTime = System.currentTimeMillis();
            Object result = joinPoint.proceed();
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            if (duration > 5000) {
                LOGGER.debug("Exceeded 5 seconds to complete API - "
                        + joinPoint.getSignature().getName()
                        + " and total time taken is " + duration + " milliseconds");
            } else {
                LOGGER.debug("Time Taken to complete API - "
                        + joinPoint.getSignature().getName()
                        + " is " + duration + " milliseconds");
            }

            return result;

        } catch (IllegalArgumentException e) {
            LOGGER.error("Illegal argument: {} in {}()",
                    Arrays.toString(joinPoint.getArgs()),
                    joinPoint.getSignature().getName());
            throw e;
        }
    }
}
