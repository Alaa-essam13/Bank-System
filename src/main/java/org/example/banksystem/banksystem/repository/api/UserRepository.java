package org.example.banksystem.banksystem.repository.api;

import org.example.banksystem.banksystem.entity.User;
import org.springframework.http.ResponseEntity;

public interface UserRepository {

    ResponseEntity<Void> createUser();

    ResponseEntity<User> findByUsername(String username);
}
