package com.stackly.ftps.controller;


import com.stackly.ftps.dto.AccountRequestDto;
import com.stackly.ftps.dto.AccountResponseDto;
import com.stackly.ftps.payload.ApiResponse;
import com.stackly.ftps.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
@Tag(name = "Account APIs",
        description = "Account management APIs")

public class AccountController {

    private final AccountService accountService;

    @Operation(summary = "Create account")

    @PostMapping
    public ApiResponse<AccountResponseDto>
    createAccount(
            @RequestBody
            AccountRequestDto requestDto) {

        return ApiResponse
                .<AccountResponseDto>builder()
                .success(true)
                .message("Account created successfully")
                .data(accountService
                        .createAccount(requestDto))
                .build();
    }


    @GetMapping("/{id}")
    public AccountResponseDto getAccount(
            @PathVariable Long id) {

        return accountService.getAccountById(id);
    }
}
