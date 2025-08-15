package org.example.banksystem.banksystem.repository.api.jpa;

import org.example.banksystem.banksystem.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleJPARepository extends JpaRepository<Role, Integer> {
}
