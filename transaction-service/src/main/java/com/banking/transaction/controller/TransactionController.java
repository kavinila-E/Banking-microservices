
package com.banking.transaction.controller;

import com.banking.transaction.entity.Transaction;
import com.banking.transaction.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Transaction> create(@RequestBody Transaction t) {
        return ResponseEntity.status(201).body(service.save(t));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody Map<String, Object> payload) {
        // Simplified transfer: save transaction record with status PENDING -> COMPLETED
        Transaction t = new Transaction();
        t.setFromAccountId(Long.valueOf(String.valueOf(payload.get("from"))));
        t.setToAccountId(Long.valueOf(String.valueOf(payload.get("to"))));
        t.setAmount(new java.math.BigDecimal(String.valueOf(payload.get("amount"))));
        t.setStatus("COMPLETED");
        return ResponseEntity.ok(service.save(t));
    }

    @GetMapping("/account/{id}")
    public ResponseEntity<List<Transaction>> byAccount(@PathVariable Long id) {
        return ResponseEntity.ok(service.byAccount(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> get(@PathVariable Long id) {
        return ResponseEntity.of(java.util.Optional.ofNullable(service.get(id)));
    }
}
