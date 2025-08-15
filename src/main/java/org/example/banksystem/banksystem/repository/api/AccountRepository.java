package org.example.banksystem.banksystem.repository.api;

import org.example.banksystem.banksystem.entity.Account;
import org.springframework.http.ResponseEntity;

public interface AccountRepository {

    ResponseEntity<Void> createAccount();

    ResponseEntity<Void> getAccountDetails(String username);

    ResponseEntity<Void> getAllAccounts(String username);

    ResponseEntity<Void> deleteAccount(String username);
}
