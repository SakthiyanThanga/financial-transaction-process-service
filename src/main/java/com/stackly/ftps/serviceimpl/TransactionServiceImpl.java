package com.stackly.ftps.serviceimpl;

import com.stackly.ftps.dto.*;
import com.stackly.ftps.entity.Account;
import com.stackly.ftps.entity.Transaction;
import com.stackly.ftps.entity.TransactionStatus;
import com.stackly.ftps.exception.DuplicateTransactionException;
import com.stackly.ftps.exception.InsufficientBalanceException;
import com.stackly.ftps.exception.ResourceNotFoundException;
import com.stackly.ftps.repository.AccountRepository;
import com.stackly.ftps.repository.TransactionRepository;
import com.stackly.ftps.service.AuditService;
import com.stackly.ftps.service.FraudService;
import com.stackly.ftps.service.TransactionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl
        implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final FraudService fraudService;
    private final AuditService auditService;


    @Override
    @Transactional
    public TransactionResponseDto debit(
            DebitRequestDto requestDto) {

        validateIdempotency(
                requestDto.getIdempotencyKey());

        try {

            fraudService.validateTransaction(
                    requestDto.getAmount());

        } catch (Exception ex) {

            Transaction failedTransaction =
                    Transaction.builder()
                            .fromAccount(
                                    requestDto.getAccountNumber())
                            .amount(requestDto.getAmount())
                            .currency(requestDto.getCurrency())
                            .status(TransactionStatus.FAILED)
                            .idempotencyKey(
                                    requestDto.getIdempotencyKey())
                            .build();

            transactionRepository.save(
                    failedTransaction);

            throw ex;
        }




        Account account = accountRepository
                .findByAccountNumber(
                        requestDto.getAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found"));

        if (account.getBalance()
                .compareTo(requestDto.getAmount()) < 0) {

            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        account.setBalance(
                account.getBalance()
                        .subtract(requestDto.getAmount()));

        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .fromAccount(account.getAccountNumber())
                .amount(requestDto.getAmount())
                .currency(requestDto.getCurrency())
                .status(TransactionStatus.SUCCESS)
                .idempotencyKey(
                        requestDto.getIdempotencyKey())
                .build();

        Transaction saved =
                transactionRepository.save(transaction);

        auditService.logTransaction(
                saved.getTransactionId(),
                "DEBIT",
                "Debit transaction successful");


        return mapToDto(saved);
    }

    @Override
    @Transactional
    public TransactionResponseDto credit(
            CreditRequestDto requestDto) {

        validateIdempotency(
                requestDto.getIdempotencyKey());

        try {

            fraudService.validateTransaction(
                    requestDto.getAmount());

        } catch (Exception ex) {

            Transaction failedTransaction =
                    Transaction.builder()
                            .toAccount(
                                    requestDto.getAccountNumber())
                            .amount(requestDto.getAmount())
                            .currency(requestDto.getCurrency())
                            .status(TransactionStatus.FAILED)
                            .idempotencyKey(
                                    requestDto.getIdempotencyKey())
                            .build();

            transactionRepository.save(
                    failedTransaction);

            throw ex;
        }




        Account account = accountRepository
                .findByAccountNumber(
                        requestDto.getAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found"));

        account.setBalance(
                account.getBalance()
                        .add(requestDto.getAmount()));

        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .toAccount(account.getAccountNumber())
                .amount(requestDto.getAmount())
                .currency(requestDto.getCurrency())
                .status(TransactionStatus.SUCCESS)
                .idempotencyKey(
                        requestDto.getIdempotencyKey())
                .build();

        Transaction saved =
                transactionRepository.save(transaction);

        auditService.logTransaction(
                saved.getTransactionId(),
                "CREDIT",
                "Credit transaction successful");


        return mapToDto(saved);
    }

    @Override
    @Transactional
    public TransactionResponseDto transfer(
            TransferRequestDto requestDto) {

        validateIdempotency(
                requestDto.getIdempotencyKey());

        try {

            fraudService.validateTransaction(
                    requestDto.getAmount());

        } catch (Exception ex) {

            Transaction failedTransaction =
                    Transaction.builder()
                            .fromAccount(
                                    requestDto.getFromAccount())
                            .toAccount(
                                    requestDto.getToAccount())
                            .amount(requestDto.getAmount())
                            .currency(requestDto.getCurrency())
                            .status(TransactionStatus.FAILED)
                            .idempotencyKey(
                                    requestDto.getIdempotencyKey())
                            .build();

            transactionRepository.save(
                    failedTransaction);

            throw ex;
        }



        Account sender = accountRepository
                .findByAccountNumber(
                        requestDto.getFromAccount())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sender account not found"));

        Account receiver = accountRepository
                .findByAccountNumber(
                        requestDto.getToAccount())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Receiver account not found"));

        if (sender.getBalance()
                .compareTo(requestDto.getAmount()) < 0) {

            throw new InsufficientBalanceException(
                    "Insufficient balance");
        }

        sender.setBalance(
                sender.getBalance()
                        .subtract(requestDto.getAmount()));

        receiver.setBalance(
                receiver.getBalance()
                        .add(requestDto.getAmount()));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction transaction = Transaction.builder()
                .fromAccount(sender.getAccountNumber())
                .toAccount(receiver.getAccountNumber())
                .amount(requestDto.getAmount())
                .currency(requestDto.getCurrency())
                .status(TransactionStatus.SUCCESS)
                .idempotencyKey(
                        requestDto.getIdempotencyKey())
                .build();

        Transaction saved =
                transactionRepository.save(transaction);

        auditService.logTransaction(
                saved.getTransactionId(),
                "TRANSFER",
                "Transfer transaction successful");



        return mapToDto(saved);
    }

    @Override
    public TransactionResponseDto getTransaction(
            String transactionId) {

        Transaction transaction =
                transactionRepository.findById(transactionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Transaction not found"));

        return mapToDto(transaction);
    }

    private void validateIdempotency(String key) {

        if (transactionRepository
                .findByIdempotencyKey(key)
                .isPresent()) {

            throw new DuplicateTransactionException(
                    "Duplicate transaction request");
        }
    }

    private TransactionResponseDto mapToDto(
            Transaction transaction) {

        return TransactionResponseDto.builder()
                .transactionId(
                        transaction.getTransactionId())
                .fromAccount(
                        transaction.getFromAccount())
                .toAccount(
                        transaction.getToAccount())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
    @Override
    public Page<TransactionResponseDto>
    getTransactionHistory(Pageable pageable) {

        return transactionRepository
                .findAll(pageable)
                .map(this::mapToDto);
    }

    @Override
    public MetricsResponseDto getMetrics() {

        long total =
                transactionRepository.count();

        long success =
                transactionRepository.countByStatus(
                        TransactionStatus.SUCCESS);

        long failed =
                transactionRepository.countByStatus(
                        TransactionStatus.FAILED);

        return MetricsResponseDto.builder()
                .totalTransactions(total)
                .successfulTransactions(success)
                .failedTransactions(failed)
                .build();
    }

    @Override
    public String retryTransaction(
            String transactionId) {

        Transaction transaction =
                transactionRepository.findById(
                                transactionId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Transaction not found"));

        if (transaction.getStatus()
                != TransactionStatus.FAILED) {

            return "Only FAILED transactions can retry";
        }

        transaction.setStatus(
                TransactionStatus.RETRY);

        transactionRepository.save(transaction);

        return "Retry initiated successfully";
    }


}
