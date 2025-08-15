package org.example.banksystem.banksystem.repository.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.entity.User;
import org.example.banksystem.banksystem.repository.api.UserRepository;
import org.example.banksystem.banksystem.repository.api.jpa.UserJPARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class UserRepositoryImp implements UserRepository {

    private final UserJPARepository userJPARepository;

    @Override
    public ResponseEntity<Void> createUser() {
        return null;
    }

    @Override
    public ResponseEntity<User> findByUsername(String username) {
        return null;
    }
}
