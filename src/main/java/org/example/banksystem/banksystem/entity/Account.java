package org.example.banksystem.banksystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter
@Getter
public class Account extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String accountNumber;

    @Column
    private AccountType accountType;

    @Column
    private BigDecimal balance;

    @Column
    private String currency;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


}
