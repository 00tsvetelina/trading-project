package com.demo.trading_project.service;

import com.demo.trading_project.dto.AccountDto;
import com.demo.trading_project.dto.TransactionDto;
import com.demo.trading_project.dto.TransactionRequest;
import com.demo.trading_project.model.Account;
import com.demo.trading_project.model.Transaction;
import com.demo.trading_project.repository.AccountRepository;
import com.demo.trading_project.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final ModelMapper modelMapper;

    List<TransactionDto> getTransactionByAccount(AccountDto accountDto) {
        Account account = accountRepository.getAccountById(accountDto.getId())
                .orElseThrow(() -> new RuntimeException(String.format("Account with id %d not found", accountDto.getId())));

        return transactionRepository.findTransactionsByAccount(account).stream()
                .map(transaction -> modelMapper.map(transaction, TransactionDto.class))
                .toList();
    }

    @Transactional
    public TransactionDto addTransaction(TransactionRequest transactionRequest) {
        Account account = accountRepository.getAccountById(transactionRequest.accountId())
                .orElseThrow(() -> new RuntimeException(String.format("Account with id %d not found", transactionRequest.accountId())));

        BigDecimal balance = account.getBalance();
        balance = balance.add(transactionRequest.amount());

        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        account.setBalance(balance);

        Transaction tx = new Transaction();
        tx.setAmount(transactionRequest.amount());
        tx.setCreatedAt(LocalDateTime.now());
        tx.setAccount(account);

        transactionRepository.save(tx);

        return modelMapper.map(tx, TransactionDto.class);
    }
}
