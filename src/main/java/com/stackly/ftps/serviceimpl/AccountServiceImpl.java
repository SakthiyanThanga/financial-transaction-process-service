package com.stackly.ftps.serviceimpl;

import com.stackly.ftps.dto.AccountRequestDto;
import com.stackly.ftps.dto.AccountResponseDto;
import com.stackly.ftps.entity.Account;
import com.stackly.ftps.entity.AccountStatus;
import com.stackly.ftps.exception.ResourceNotFoundException;
import com.stackly.ftps.repository.AccountRepository;
import com.stackly.ftps.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponseDto createAccount(
            AccountRequestDto requestDto) {

        Account account = Account.builder()
                .accountHolderName(
                        requestDto.getAccountHolderName())
                .accountNumber(
                        requestDto.getAccountNumber())
                .balance(requestDto.getBalance())
                .status(AccountStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();

        Account savedAccount =
                accountRepository.save(account);

        return mapToDto(savedAccount);
    }

    @Override
    public AccountResponseDto getAccountById(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found"));

        return mapToDto(account);
    }

    private AccountResponseDto mapToDto(Account account) {

        return AccountResponseDto.builder()
                .accountId(account.getAccountId())
                .accountHolderName(
                        account.getAccountHolderName())
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .status(account.getStatus())
                .createdAt(account.getCreatedAt())
                .build();
    }
}