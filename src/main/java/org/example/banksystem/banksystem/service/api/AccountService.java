package org.example.banksystem.banksystem.service.api;

import org.example.banksystem.banksystem.entity.Account;
import org.springframework.http.ResponseEntity;

public interface AccountService {

    ResponseEntity<Void> createAccount(Account account);

    ResponseEntity<Void> getAccountDetails();

    ResponseEntity<Void> getAllAccounts();

    ResponseEntity<Void> closeAccount();

}
