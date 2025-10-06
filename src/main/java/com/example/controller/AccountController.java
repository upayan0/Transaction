package com.example.controller;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import com.example.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/accounts")
public class AccountController {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private AccountService accountService;
    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountRepository.save(account);
    }
    @GetMapping
    public List<Account> getAccounts() {
        return accountRepository.findAll();
    }
    @PostMapping("/deposit/{id}/{amount}")
    public String deposit(@PathVariable Long id, @PathVariable Double amount) {
        accountService.deposit(id, amount);
        return "Deposited " + amount + " to account " + id;
    }
    @PostMapping("/withdraw/{id}/{amount}")
    public String withdraw(@PathVariable Long id, @PathVariable Double amount) {
        try{
            accountService.withdraw(id, amount);
            return "Withdrew " + amount + " from account " + id;
        }
        catch (RuntimeException e){
            return e.getMessage();
        }
    }
    @PostMapping("/transfer/{fromId}/{toId}/{amount}")
    public String transfer(@PathVariable Long fromId, @PathVariable Long toId, @PathVariable Double amount) {
        try{
            accountService.transfer(fromId, toId, amount);
            return "Transferred " + amount + " from account " + fromId + " to account " + toId;
        }
        catch (RuntimeException e){
            return e.getMessage();
        }
    }
}