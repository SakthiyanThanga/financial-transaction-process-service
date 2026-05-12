package com.stackly.ftps.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferRequestDto {

    @NotBlank
    private String fromAccount;

    @NotBlank
    private String toAccount;

    @DecimalMin(value = "1.0")
    private BigDecimal amount;

    @NotBlank
    private String currency;

    @NotBlank
    private String idempotencyKey;
}
