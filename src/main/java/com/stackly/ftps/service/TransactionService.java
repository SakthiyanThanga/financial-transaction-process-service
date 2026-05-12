package com.stackly.ftps.service;

import com.stackly.ftps.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    TransactionResponseDto debit(
            DebitRequestDto requestDto);

    TransactionResponseDto credit(
            CreditRequestDto requestDto);

    TransactionResponseDto transfer(
            TransferRequestDto requestDto);

    TransactionResponseDto getTransaction(
            String transactionId);

    Page<TransactionResponseDto>
    getTransactionHistory(Pageable pageable);

    MetricsResponseDto getMetrics();

    String retryTransaction(String transactionId);



}
