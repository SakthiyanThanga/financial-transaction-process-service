package com.stackly.ftps.serviceimpl;

import com.stackly.ftps.entity.TransactionAudit;
import com.stackly.ftps.repository.TransactionAuditRepository;
import com.stackly.ftps.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final TransactionAuditRepository
            transactionAuditRepository;

    @Override
    public void logTransaction(
            String transactionId,
            String eventType,
            String message) {

        TransactionAudit audit = TransactionAudit.builder()
                .transactionId(transactionId)
                .eventType(eventType)
                .message(message)
                .build();

        transactionAuditRepository.save(audit);
    }
}
