package org.example.banksystem.banksystem.service.impl;

import lombok.AllArgsConstructor;
import org.example.banksystem.banksystem.entity.Role;
import org.example.banksystem.banksystem.repository.api.RoleRepository;
import org.example.banksystem.banksystem.service.api.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RoleServiceImp implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public ResponseEntity<Void> createRole(Role role) {
        return null;
    }

    @Override
    public ResponseEntity<Void> updateRole(Role role) {
        return null;
    }

    @Override
    public ResponseEntity<Void> deleteRole(Role role) {
        return null;
    }

    @Override
    public ResponseEntity<List<Role>> getAllRoles() {
        return null;
    }
}
