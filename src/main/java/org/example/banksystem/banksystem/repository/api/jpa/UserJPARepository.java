package org.example.banksystem.banksystem.repository.api.jpa;

import org.example.banksystem.banksystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserJPARepository extends JpaRepository<User, Long> {
}
