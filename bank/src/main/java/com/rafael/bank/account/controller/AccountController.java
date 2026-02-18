package com.rafael.bank.account.controller;

import com.rafael.bank.account.dto.AccountDTO;
import com.rafael.bank.account.dto.CreateAccountRequest;
import com.rafael.bank.account.dto.DepositRequest;
import com.rafael.bank.account.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public AccountDTO create(@RequestBody CreateAccountRequest request) {
        return service.createAccount(request.getOwnerName());
    }

    @PostMapping("/{id}/deposit")
    public AccountDTO deposit(
            @PathVariable String id,
            @RequestBody DepositRequest request) {

        return service.deposit(id, request.getAmount());
    }
}
