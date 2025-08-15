package org.example.banksystem.banksystem.service.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.entity.Account;
import org.example.banksystem.banksystem.repository.api.AccountRepository;
import org.example.banksystem.banksystem.service.api.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class AccountServiceImp implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public ResponseEntity<Void> createAccount(Account account) {
        return null;
    }

    @Override
    public ResponseEntity<Void> getAccountDetails() {
        return null;
    }

    @Override
    public ResponseEntity<Void> getAllAccounts() {
        return null;
    }

    @Override
    public ResponseEntity<Void> closeAccount() {
        return null;
    }
}
