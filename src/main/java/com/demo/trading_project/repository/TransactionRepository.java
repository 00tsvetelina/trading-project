package com.demo.trading_project.repository;

import com.demo.trading_project.model.Account;
import com.demo.trading_project.model.Transaction;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> getTransactionById(Long id);

    List<Transaction> findTransactionsByAccount(Account account);
}
