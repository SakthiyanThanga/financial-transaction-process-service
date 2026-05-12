package com.stackly.ftps.scheduler;

import com.stackly.ftps.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReconciliationScheduler {

    private final TransactionRepository
            transactionRepository;

    @Scheduled(cron = "0 0 0 * * ?")
    public void reconcileTransactions() {

        long totalTransactions =
                transactionRepository.count();

        log.info(
                "Daily reconciliation completed. Total transactions: {}",
                totalTransactions);
    }
}
