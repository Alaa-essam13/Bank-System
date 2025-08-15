package org.example.banksystem.banksystem.service.api;

import org.example.banksystem.banksystem.entity.Account;
import org.example.banksystem.banksystem.entity.Transaction;
import org.springframework.http.ResponseEntity;

public interface TransactionService {

    ResponseEntity<Void> depositMoney();

    ResponseEntity<Void> transferMoney();

    ResponseEntity<Void> withdrawMoney();

    ResponseEntity<Void> getTransactionHistory();

    ResponseEntity<Void> getAllTransactions();

}
