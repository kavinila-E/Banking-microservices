
package com.banking.account.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String owner;
    private String currency;
    private BigDecimal balance;

    public Account(final long l, final String johnDoe, final String inr, final BigDecimal bigDecimal) {
    }

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getOwner(){return owner;} public void setOwner(String o){this.owner=o;}
    public String getCurrency(){return currency;} public void setCurrency(String c){this.currency=c;}
    public BigDecimal getBalance(){return balance;} public void setBalance(BigDecimal b){this.balance=b;}
}
