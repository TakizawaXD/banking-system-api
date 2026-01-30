package com.bank.api.controller;

import com.bank.api.dto.TransferRequest;
import com.bank.api.model.Account;
import com.bank.api.model.Transaction;
import com.bank.api.service.AccountService;
import com.bank.api.service.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/banking")
public class BankingController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    public BankingController(AccountService accountService, TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(Authentication authentication) {
        return ResponseEntity.ok(accountService.createAccount(authentication.getName()));
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getMyAccounts(Authentication authentication) {
        return ResponseEntity.ok(accountService.getUserAccounts(authentication.getName()));
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferRequest request) {
        transactionService.transfer(request.getFromAccountId(), request.getToAccountId(), request.getAmount());
        return ResponseEntity.ok("Transfer successful");
    }

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestParam Long accountId, @RequestParam BigDecimal amount) {
        transactionService.deposit(accountId, amount);
        return ResponseEntity.ok("Deposit successful");
    }

    @GetMapping("/transactions/{accountId}")
    public ResponseEntity<Page<Transaction>> getHistory(@PathVariable Long accountId, Pageable pageable) {
        return ResponseEntity.ok(transactionService.getTransactionHistory(accountId, pageable));
    }
}
