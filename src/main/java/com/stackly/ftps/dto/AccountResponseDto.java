package com.stackly.ftps.dto;

import com.stackly.ftps.entity.AccountStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class AccountResponseDto {

    private Long accountId;

    private String accountHolderName;

    private String accountNumber;

    private BigDecimal balance;

    private AccountStatus status;

    private LocalDateTime createdAt;
}
