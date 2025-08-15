package org.example.banksystem.banksystem.service.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.repository.api.UserRepository;
import org.example.banksystem.banksystem.service.api.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;

    @Override
    public ResponseEntity<Void> createUser() {
        return null;
    }
}
