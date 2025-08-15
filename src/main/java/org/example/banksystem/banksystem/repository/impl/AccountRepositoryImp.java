package org.example.banksystem.banksystem.repository.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.repository.api.AccountRepository;
import org.example.banksystem.banksystem.repository.api.jpa.AccountJPARepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class AccountRepositoryImp implements AccountRepository {

    private final AccountJPARepository accountJPARepository;

    @Override
    public ResponseEntity<Void> createAccount() {
        return null;
    }

    @Override
    public ResponseEntity<Void> getAccountDetails(String username) {
        return null;
    }

    @Override
    public ResponseEntity<Void> getAllAccounts(String username) {
        return null;
    }

    @Override
    public ResponseEntity<Void> deleteAccount(String username) {
        return null;
    }
}
