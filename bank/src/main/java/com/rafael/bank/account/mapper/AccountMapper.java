package com.rafael.bank.account.mapper;

import com.rafael.bank.account.dto.AccountDTO;
import com.rafael.bank.account.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountDTO toDTO(Account account) {
        if (account == null) {
            return null;
        }
        return new AccountDTO(
                account.getId(),
                account.getOwnerName(),
                account.getBalance()
        );
    }

    public Account toEntity(AccountDTO dto) {
        if (dto == null) {
            return null;
        }
        Account account = new Account(dto.getOwnerName());
        account.setId(dto.getId());
        account.setBalance(dto.getBalance());
        return account;
    }
}

