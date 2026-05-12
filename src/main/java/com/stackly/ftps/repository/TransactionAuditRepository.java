package com.stackly.ftps.repository;

import com.stackly.ftps.entity.TransactionAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionAuditRepository extends JpaRepository<TransactionAudit,Long> {
}
