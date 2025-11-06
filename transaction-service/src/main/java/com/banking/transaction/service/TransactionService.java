
package com.banking.transaction.service;
import com.banking.transaction.entity.Transaction;
import com.banking.transaction.repo.TransactionRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
@Service
public class TransactionService {
    private final TransactionRepository repo;
    public TransactionService(TransactionRepository repo){ this.repo=repo; }
    public Transaction save(Transaction t){ t.setCreatedAt(Instant.now()); return repo.save(t); }
    public List<Transaction> byAccount(Long accId){ return repo.findByFromAccountIdOrToAccountId(accId, accId); }
    public Transaction get(Long id){ return repo.findById(id).orElse(null); }
}
