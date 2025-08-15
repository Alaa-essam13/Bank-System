package org.example.banksystem.banksystem.repository.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.entity.Transaction;
import org.example.banksystem.banksystem.repository.api.TransactionRepository;
import org.example.banksystem.banksystem.repository.api.jpa.TransactionJPARepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class TransactionRepositoryImp implements TransactionRepository {

    private final TransactionJPARepository transactionJPARepository;

    @Override
    public ResponseEntity<Void> deposit() {
        return null;
    }

    @Override
    public ResponseEntity<Void> withdraw() {
        return null;
    }

    @Override
    public ResponseEntity<Void> transferMoney() {
        return null;
    }

    @Override
    public ResponseEntity<Void> getTransactionHistory() {
        return null;
    }

    @Override
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return null;
    }
}
