package org.example.banksystem.banksystem.service.api;

import org.example.banksystem.banksystem.entity.Role;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface RoleService {

    ResponseEntity<Void> createRole(Role role);
    ResponseEntity<Void> updateRole(Role role);
    ResponseEntity<Void> deleteRole(Role role);
    ResponseEntity<List<Role>> getAllRoles();
}
