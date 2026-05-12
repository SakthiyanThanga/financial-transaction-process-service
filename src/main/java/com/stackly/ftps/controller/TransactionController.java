package com.stackly.ftps.controller;

import com.stackly.ftps.dto.CreditRequestDto;
import com.stackly.ftps.dto.DebitRequestDto;
import com.stackly.ftps.dto.TransactionResponseDto;
import com.stackly.ftps.dto.TransferRequestDto;
import com.stackly.ftps.payload.ApiResponse;
import com.stackly.ftps.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
@Tag(name = "Account APIs",
        description = "Account management APIs")

public class TransactionController {

    private final TransactionService transactionService;

    @Operation(summary = "Debit amount")

    @PostMapping("/debit")
    public ApiResponse<TransactionResponseDto>
    debit(

            @RequestBody
            DebitRequestDto requestDto) {

        return ApiResponse
                .<TransactionResponseDto>builder()
                .success(true)
                .message("Debit successful")
                .data(transactionService
                        .debit(requestDto))
                .build();
    }

    @Operation(summary = "Credit amount")

    @PostMapping("/credit")
    public ApiResponse<TransactionResponseDto>
    credit(

            @RequestBody
            CreditRequestDto requestDto) {

        return ApiResponse
                .<TransactionResponseDto>builder()
                .success(true)
                .message("Credit successful")
                .data(transactionService
                        .credit(requestDto))
                .build();
    }

    @Operation(summary =
            "Transfer money between accounts")
    @PostMapping("/transfer")
    public ApiResponse<TransactionResponseDto>
    transfer(

            @RequestBody
            TransferRequestDto requestDto) {

        return ApiResponse
                .<TransactionResponseDto>builder()
                .success(true)
                .message("Transfer successful")
                .data(transactionService
                        .transfer(requestDto))
                .build();
    }


    @GetMapping("/{id}")
    public TransactionResponseDto getTransaction(
            @PathVariable String id) {

        return transactionService.getTransaction(id);
    }

    @GetMapping("/history")
    public Page<TransactionResponseDto>
    getHistory(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return transactionService
                .getTransactionHistory(pageable);
    }

    @PostMapping("/retry/{transactionId}")
    public String retryTransaction(
            @PathVariable String transactionId) {

        return transactionService
                .retryTransaction(transactionId);
    }


}
