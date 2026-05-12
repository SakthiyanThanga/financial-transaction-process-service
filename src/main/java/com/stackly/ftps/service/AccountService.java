package com.stackly.ftps.service;

import com.stackly.ftps.dto.AccountRequestDto;
import com.stackly.ftps.dto.AccountResponseDto;

public interface AccountService {
    AccountResponseDto createAccount(
            AccountRequestDto requestDto);

    AccountResponseDto getAccountById(Long id);
}
