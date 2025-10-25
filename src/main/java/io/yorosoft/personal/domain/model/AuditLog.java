package io.yorosoft.personal.domain.model;

import java.time.LocalDateTime;

/**
 * Entité métier AuditLog (Domain Model)
 * Représente un enregistrement d'audit
 */
public class AuditLog {
    private Long id;
    private AuditAction action;
    private String entityType;
    private Long entityId;
    private String methodName;
    private String parameters;
    private String result;
    private String errorMessage;
    private LocalDateTime timestamp;
    private Long executionTime;
    private Boolean success;
    private String ipAddress;
    private String userAgent;

    public AuditLog() {
    }

    public AuditLog(Long id, AuditAction action, String entityType, Long entityId,
                    String methodName, String parameters, String result, String errorMessage,
                    LocalDateTime timestamp, Long executionTime, Boolean success,
                    String ipAddress, String userAgent) {
        this.id = id;
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.methodName = methodName;
        this.parameters = parameters;
        this.result = result;
        this.errorMessage = errorMessage;
        this.timestamp = timestamp;
        this.executionTime = executionTime;
        this.success = success;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AuditAction getAction() {
        return action;
    }

    public void setAction(AuditAction action) {
        this.action = action;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public String getParameters() {
        return parameters;
    }

    public void setParameters(String parameters) {
        this.parameters = parameters;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(Long executionTime) {
        this.executionTime = executionTime;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
}