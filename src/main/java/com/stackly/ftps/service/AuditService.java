package com.stackly.ftps.service;

public interface AuditService {
    void logTransaction(
            String transactionId,
            String eventType,
            String message);
}
