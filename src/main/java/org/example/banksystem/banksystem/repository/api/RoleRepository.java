package org.example.banksystem.banksystem.repository.api;

import org.example.banksystem.banksystem.entity.Role;
import org.springframework.http.ResponseEntity;

public interface RoleRepository {

    ResponseEntity<Void> getAllRoles();
    ResponseEntity<Void> addRole(Role role);
    ResponseEntity<Void> removeRole(Role role);



}
