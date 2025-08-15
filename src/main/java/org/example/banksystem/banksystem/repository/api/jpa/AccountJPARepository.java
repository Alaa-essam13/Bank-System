package org.example.banksystem.banksystem.repository.api.jpa;

import org.example.banksystem.banksystem.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountJPARepository extends JpaRepository<Account, Integer> {
}
