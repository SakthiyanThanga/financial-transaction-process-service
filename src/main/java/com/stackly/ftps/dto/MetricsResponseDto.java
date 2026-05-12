package com.stackly.ftps.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MetricsResponseDto {

    private long totalTransactions;

    private long successfulTransactions;

    private long failedTransactions;
}
