package io.yorosoft.personal.infrastructure.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Aspect de monitoring des performances
 * Mesure le temps d'exécution des méthodes
 */
@Aspect
@Component
public class PerformanceMonitoringAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceMonitoringAspect.class);
    private static final long SLOW_METHOD_THRESHOLD = 1000; // ms

    @Pointcut("within(io.yorosoft.personal.infrastructure.adapter.in.rest..*)")
    public void controllerMethods() {}

    @Pointcut("within(io.yorosoft.personal.application.service..*)")
    public void serviceMethods() {}

    @Around("controllerMethods() || serviceMethods()")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - startTime;
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        if (executionTime > SLOW_METHOD_THRESHOLD) {
            logger.warn("⚠️  [{}] Méthode lente détectée: {}() - Temps d'exécution: {} ms",
                    className, methodName, executionTime);
        } else {
            logger.info("⏱️  [{}] Performance de {}() - Temps d'exécution: {} ms",
                    className, methodName, executionTime);
        }

        return result;
    }
}
