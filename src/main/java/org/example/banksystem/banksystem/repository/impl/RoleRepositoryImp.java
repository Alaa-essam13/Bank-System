package org.example.banksystem.banksystem.repository.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.entity.Role;
import org.example.banksystem.banksystem.repository.api.RoleRepository;
import org.example.banksystem.banksystem.repository.api.jpa.RoleJPARepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class RoleRepositoryImp implements RoleRepository {

    private final RoleJPARepository roleJPARepository;

    @Override
    public ResponseEntity<Void> getAllRoles() {
        return null;
    }

    @Override
    public ResponseEntity<Void> addRole(Role role) {
        return null;
    }

    @Override
    public ResponseEntity<Void> removeRole(Role role) {
        return null;
    }
}
