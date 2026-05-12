package com.stackly.ftps.dto;


import com.stackly.ftps.entity.TransactionStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponseDto {

    private String transactionId;

    private String fromAccount;

    private String toAccount;

    private BigDecimal amount;

    private String currency;

    private TransactionStatus status;

    private LocalDateTime createdAt;
}
