package org.example.banksystem.banksystem.repository.api;

import org.example.banksystem.banksystem.entity.Transaction;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionRepository {

    ResponseEntity<Void> deposit();

    ResponseEntity<Void> withdraw();

    ResponseEntity<Void> transferMoney();

    ResponseEntity<Void> getTransactionHistory();

    ResponseEntity<List<Transaction>> getAllTransactions();

}
