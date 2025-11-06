
package com.banking.account.service;

import com.banking.account.entity.Account;
import com.banking.account.repo.AccountRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
	private final AccountRepository repo;

	public AccountService(AccountRepository repo) {
		this.repo = repo;
	}

	public Account create(Account a) {
		if (a.getBalance() == null)
			a.setBalance(BigDecimal.ZERO);
		return repo.save(a);
	}

	public Account get(Long id) {
		return repo.findById(id).orElse(null);
	}

	public List<Account> all() {
		return repo.findAll();
	}

	public Account updateBalance(Long id, BigDecimal newBal) {
		Optional<Account> acc = repo.findById(id);
		if (acc.isPresent()) {
			Account a = acc.get();
			a.setBalance(newBal);
			return repo.save(a);
		}
		return null;
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
}
