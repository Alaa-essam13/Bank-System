package org.example.banksystem.banksystem.service.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.repository.api.TransactionRepository;
import org.example.banksystem.banksystem.service.api.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TransactionServiceImp implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public ResponseEntity<Void> depositMoney() {
        return null;
    }

    @Override
    public ResponseEntity<Void> transferMoney() {
        return null;
    }

    @Override
    public ResponseEntity<Void> withdrawMoney() {
        return null;
    }

    @Override
    public ResponseEntity<Void> getTransactionHistory() {
        return null;
    }

    @Override
    public ResponseEntity<Void> getAllTransactions() {
        return null;
    }
}
