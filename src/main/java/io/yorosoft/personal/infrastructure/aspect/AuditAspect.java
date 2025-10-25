package io.yorosoft.personal.infrastructure.aspect;

import io.yorosoft.personal.domain.model.AuditAction;
import io.yorosoft.personal.domain.model.AuditLog;
import io.yorosoft.personal.domain.port.in.CreateAuditLogUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * Aspect d'audit
 * Enregistre automatiquement toutes les opérations CRUD
 */
@Aspect
@Component
public class AuditAspect {

    private static final Logger logger = LoggerFactory.getLogger(AuditAspect.class);
    private final CreateAuditLogUseCase createAuditLogUseCase;

    public AuditAspect(CreateAuditLogUseCase createAuditLogUseCase) {
        this.createAuditLogUseCase = createAuditLogUseCase;
    }

    @Pointcut("execution(* io.yorosoft.personal.domain.port.in.CreateEmployeeUseCase.createEmployee(..))")
    public void createEmployeeMethods() {}

    @Pointcut("execution(* io.yorosoft.personal.domain.port.in.UpdateEmployeeUseCase.updateEmployee(..)) || " +
              "execution(* io.yorosoft.personal.domain.port.in.UpdateEmployeeUseCase.updateEmployeeStatus(..))")
    public void updateEmployeeMethods() {}

    @Pointcut("execution(* io.yorosoft.personal.domain.port.in.DeleteEmployeeUseCase.deleteEmployee(..))")
    public void deleteEmployeeMethods() {}

    @Around("createEmployeeMethods()")
    public Object auditCreate(ProceedingJoinPoint joinPoint) throws Throwable {
        return auditOperation(joinPoint, AuditAction.CREATE);
    }

    @Around("updateEmployeeMethods()")
    public Object auditUpdate(ProceedingJoinPoint joinPoint) throws Throwable {
        return auditOperation(joinPoint, AuditAction.UPDATE);
    }

    @Around("deleteEmployeeMethods()")
    public Object auditDelete(ProceedingJoinPoint joinPoint) throws Throwable {
        return auditOperation(joinPoint, AuditAction.DELETE);
    }

    private Object auditOperation(ProceedingJoinPoint joinPoint, AuditAction action) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        String parameters = Arrays.toString(args);

        // Récupérer les informations de la requête HTTP
        String ipAddress = null;
        String userAgent = null;
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                ipAddress = request.getRemoteAddr();
                userAgent = request.getHeader("User-Agent");
            }
        } catch (Exception e) {
            logger.debug("Impossible de récupérer les informations de la requête HTTP", e);
        }

        AuditLog auditLog = new AuditLog();
        auditLog.setAction(action);
        auditLog.setEntityType("Employee");
        auditLog.setMethodName(methodName);
        auditLog.setParameters(truncate(parameters, 2000));
        auditLog.setTimestamp(LocalDateTime.now());
        auditLog.setIpAddress(ipAddress);
        auditLog.setUserAgent(truncate(userAgent, 500));

        Object result = null;
        try {
            result = joinPoint.proceed();

            // Extraire l'ID de l'entité du résultat
            Long entityId = extractEntityId(args, result);
            auditLog.setEntityId(entityId);
            auditLog.setResult(truncate(result != null ? result.getClass().getSimpleName() : "void", 5000));
            auditLog.setSuccess(true);

            logger.info("📝 Audit {} enregistré pour l'entité Employee ID: {}", action, entityId);

        } catch (Throwable ex) {
            auditLog.setSuccess(false);
            auditLog.setErrorMessage(truncate(ex.getMessage(), 1000));

            logger.error("📝 Audit {} échoué: {}", action, ex.getMessage());
            throw ex;
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditLog.setExecutionTime(executionTime);

            // Sauvegarder le log d'audit de manière asynchrone pour ne pas impacter les performances
            try {
                createAuditLogUseCase.createAuditLog(auditLog);
            } catch (Exception e) {
                logger.error("Erreur lors de la sauvegarde du log d'audit", e);
            }
        }

        return result;
    }

    private Long extractEntityId(Object[] args, Object result) {
        // Essayer d'extraire l'ID du premier argument (pour UPDATE et DELETE)
        if (args != null && args.length > 0 && args[0] instanceof Long) {
            return (Long) args[0];
        }

        // Essayer d'extraire l'ID du résultat (pour CREATE)
        if (result != null) {
            try {
                java.lang.reflect.Method getIdMethod = result.getClass().getMethod("getId");
                Object id = getIdMethod.invoke(result);
                if (id instanceof Long) {
                    return (Long) id;
                }
            } catch (Exception e) {
                // Ignore
            }
        }

        return null;
    }

    private String truncate(String value, int maxLength) {
        if (value == null) {
            return null;
        }
        return value.length() > maxLength ? value.substring(0, maxLength) : value;
    }
}
