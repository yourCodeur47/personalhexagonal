package io.yorosoft.personal.infrastructure.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Aspect de logging
 * Log automatiquement l'entrée et la sortie des méthodes
 */
@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // Pointcut pour tous les contrôleurs
    @Pointcut("within(io.yorosoft.personal.infrastructure.adapter.in.rest..*)")
    public void controllerMethods() {}

    // Pointcut pour tous les services
    @Pointcut("within(io.yorosoft.personal.application.service..*)")
    public void serviceMethods() {}

    @Before("controllerMethods() || serviceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        logger.info("➡️  [{}] Appel de la méthode: {}() avec paramètres: {}",
                className, methodName, Arrays.toString(args));
    }

    @AfterReturning(pointcut = "controllerMethods() || serviceMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String resultType = result != null ? result.getClass().getSimpleName() : "void";

        logger.info("✅ [{}] Méthode {}() terminée avec succès. Résultat: {}",
                className, methodName, resultType);
    }

    @AfterThrowing(pointcut = "controllerMethods() || serviceMethods()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        logger.error("❌ [{}] Erreur dans la méthode {}(): {} - {}",
                className, methodName, exception.getClass().getSimpleName(), exception.getMessage());
    }
}
