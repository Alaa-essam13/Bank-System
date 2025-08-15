package org.example.banksystem.banksystem.service.api;

import org.example.banksystem.banksystem.entity.User;
import org.springframework.http.ResponseEntity;

public interface UserService {

    ResponseEntity<Void> createUser();

}
