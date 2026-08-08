package com.tessera.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tessera.entity.SystemAuditLog;
import com.tessera.entity.SystemUser;
import com.tessera.repository.SystemAuditLogRepository;
import com.tessera.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditLogAspect {

    private final SystemAuditLogRepository auditLogRepository;
    private final SystemUserRepository userRepository;
    private final ObjectMapper objectMapper;

    @Around("@annotation(org.springframework.transaction.annotation.Transactional)")
    public Object auditTransactionalMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        org.aspectj.lang.reflect.MethodSignature signature = (org.aspectj.lang.reflect.MethodSignature) joinPoint.getSignature();
        java.lang.reflect.Method method = signature.getMethod();
        org.springframework.transaction.annotation.Transactional transactional = 
            org.springframework.core.annotation.AnnotationUtils.findAnnotation(method, org.springframework.transaction.annotation.Transactional.class);
        
        if (transactional == null) {
            transactional = org.springframework.core.annotation.AnnotationUtils.findAnnotation(joinPoint.getTarget().getClass(), org.springframework.transaction.annotation.Transactional.class);
        }
        
        if (transactional != null && transactional.readOnly()) {
            return joinPoint.proceed(); // Skip auditing for read-only transactions
        }

        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();

        String payloadBefore = null;
        try {
            payloadBefore = objectMapper.writeValueAsString(args);
        } catch (Exception e) {
            log.warn("Could not serialize arguments for audit log");
        }

        Object result = joinPoint.proceed();

        String payloadAfter = null;
        try {
            if (result != null) {
                payloadAfter = objectMapper.writeValueAsString(result);
            } else {
                payloadAfter = "{\"result\": \"void or null\"}";
            }
        } catch (Exception e) {
            log.warn("Could not serialize return value for audit log");
        }

        try {
            SystemUser currentUser = getCurrentUser();
            if (currentUser != null) {
                SystemAuditLog auditLog = SystemAuditLog.builder()
                        .user(currentUser)
                        .actionType(className + "." + methodName)
                        .targetEntityType(className)
                        .targetRecordId(0L) // Set default 0, could be refined
                        .payloadBefore(payloadBefore)
                        .payloadAfter(payloadAfter)
                        .build();
                auditLogRepository.save(auditLog);
            }
        } catch (Exception e) {
            log.error("Failed to save audit log: ", e);
        }

        return result;
    }

    private SystemUser getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getName() != null && !auth.getName().equals("anonymousUser")) {
            return userRepository.findByEmail(auth.getName()).orElse(null);
        }
        return null;
    }
}
