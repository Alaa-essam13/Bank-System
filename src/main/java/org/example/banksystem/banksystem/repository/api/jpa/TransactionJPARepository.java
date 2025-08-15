package org.example.banksystem.banksystem.repository.api.jpa;

import org.example.banksystem.banksystem.entity.Transaction;
import org.springframework.data.repository.CrudRepository;

public interface TransactionJPARepository extends CrudRepository<Transaction, Long> {
}
