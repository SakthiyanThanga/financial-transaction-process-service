package com.stackly.ftps.scheduler;

import com.stackly.ftps.entity.Transaction;
import com.stackly.ftps.entity.TransactionStatus;
import com.stackly.ftps.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class RetryScheduler {

    private final TransactionRepository
            transactionRepository;

    @Scheduled(fixedRate = 60000)
    public void retryFailedTransactions() {

        List<Transaction> failedTransactions =
                transactionRepository.findAll()
                        .stream()
                        .filter(transaction ->
                                transaction.getStatus()
                                        == TransactionStatus.RETRY)
                        .toList();

        for (Transaction transaction
                : failedTransactions) {

            transaction.setStatus(
                    TransactionStatus.SUCCESS);

            transactionRepository.save(
                    transaction);

            log.info(
                    "Retried transaction success: {}",
                    transaction.getTransactionId());
        }
    }
}
