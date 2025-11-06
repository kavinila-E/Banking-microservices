package com.banking.account.controller;

import com.banking.account.entity.Account;
import com.banking.account.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	private final AccountService service;
	private Account a;

	public AccountController(AccountService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<Account> create(@RequestBody Account a) {
		return ResponseEntity.status(201).body(service.create(a));
	}

	@GetMapping
	public ResponseEntity<List<Account>> all() {
		return ResponseEntity.ok(service.all());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Account> get(@PathVariable Long id) {
		return ResponseEntity.of(java.util.Optional.ofNullable(service.get(id)));
	}

	@GetMapping("/{id}/balance")
	public ResponseEntity<?> balance(@PathVariable Long id) {
		a = service.get(id);
		if (a == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(a.getBalance());
	}

	@PutMapping("/{id}/balance")
	public ResponseEntity<Object> updateBalance(@PathVariable Long id, @RequestBody BigDecimal newBal) {
		Object a = service.updateBalance(id, newBal);
		if (a == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(a);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
