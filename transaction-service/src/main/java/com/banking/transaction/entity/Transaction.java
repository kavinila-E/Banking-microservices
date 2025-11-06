
package com.banking.transaction.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long fromAccountId;
    private Long toAccountId;
    private BigDecimal amount;
    private String status;
    private Instant createdAt;
    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getFromAccountId(){return fromAccountId;} public void setFromAccountId(Long v){this.fromAccountId=v;}
    public Long getToAccountId(){return toAccountId;} public void setToAccountId(Long v){this.toAccountId=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal a){this.amount=a;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant t){this.createdAt=t;}
}
