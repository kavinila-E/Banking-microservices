
package com.banking.account.repo;
import com.banking.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccountRepository extends JpaRepository<Account, Long> { }
