package com.stackly.ftps.controller;

import com.stackly.ftps.dto.MetricsResponseDto;
import com.stackly.ftps.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Tag(name = "Account APIs",
        description = "Account management APIs")

public class MetricsController {

    private final TransactionService
            transactionService;

    @Operation(summary = "Get transaction metrics")

    @GetMapping("/metrics")
    public MetricsResponseDto getMetrics() {

        return transactionService.getMetrics();
    }
}
