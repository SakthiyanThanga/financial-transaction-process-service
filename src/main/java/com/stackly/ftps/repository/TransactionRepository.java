package com.stackly.ftps.repository;

import com.stackly.ftps.entity.Transaction;
import com.stackly.ftps.entity.TransactionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepository
        extends JpaRepository<Transaction, String> {

    Optional<Transaction>
    findByIdempotencyKey(String key);

    boolean existsByIdempotencyKey(String key);

    Page<Transaction> findByStatus(
            TransactionStatus status,
            Pageable pageable);

    long countByStatus(
            TransactionStatus status);
}
