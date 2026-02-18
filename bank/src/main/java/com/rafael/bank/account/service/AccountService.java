package com.rafael.bank.account.service;

import com.rafael.bank.account.dto.AccountDTO;
import com.rafael.bank.account.entity.Account;
import com.rafael.bank.account.mapper.AccountMapper;
import com.rafael.bank.account.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository repository;
    private final AccountMapper mapper;

    public AccountService(AccountRepository repository, AccountMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public AccountDTO createAccount(String ownerName) {
        Account account = new Account(ownerName);
        Account savedAccount = repository.save(account);
        return mapper.toDTO(savedAccount);
    }

    public AccountDTO deposit(String id, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        Account account = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        account.setBalance(account.getBalance().add(amount));

        Account savedAccount = repository.save(account);
        return mapper.toDTO(savedAccount);
    }
}
