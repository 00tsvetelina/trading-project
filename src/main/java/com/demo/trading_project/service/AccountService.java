package com.demo.trading_project.service;

import com.demo.trading_project.dto.AccountDto;
import com.demo.trading_project.dto.UserDto;
import com.demo.trading_project.model.Account;
import com.demo.trading_project.model.User;
import com.demo.trading_project.repository.AccountRepository;
import com.demo.trading_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    ModelMapper modelMapper;
    private final UserRepository userRepository;

    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.getAccountById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Account with id %d not found", id)));

        return modelMapper.map(account, AccountDto.class);
    }

    public List<AccountDto> findAccountsByUser(UserDto userDto) {
        User user = userRepository.findUserById(userDto.getId())
                .orElseThrow(() -> new RuntimeException(String.format("Account with id %d not found", userDto.getId())));

        List<Account> accounts = accountRepository.findAccountsByUser(user);
        return accounts.stream()
                .map(account -> modelMapper.map(account, AccountDto.class)).toList();

    }
}
