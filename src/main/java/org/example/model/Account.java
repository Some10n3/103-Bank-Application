package org.example.model;

import java.math.BigDecimal;

public class Account {
    private final long id;
    private BigDecimal balance;

    // constructor
    public Account(long id, BigDecimal balance){
        this.id = id;
        this.balance = balance;
    }

    // getters
    public long getId() { return this.id; }
    public BigDecimal getBalance() { return this.balance; }

    public void deposit(BigDecimal depositAmount){
        this.balance = this.balance.add(depositAmount);
    }

    public void transfer(BigDecimal transferAmount, Account recievingAccount){
        if(checkSufficientAmount(transferAmount)) {
            recievingAccount.balance = recievingAccount.balance.add(transferAmount);
            this.balance = this.balance.subtract(transferAmount);
        }
        else {
            throw new RuntimeException("Insufficient balance.");
        }
    }

    public void withdraw(BigDecimal withdrawAmount){
        if(checkSufficientAmount(withdrawAmount)) {
            this.balance = this.balance.subtract(withdrawAmount);
        }
        else {
            throw new RuntimeException("Insufficient balance.");
        }
    }

    public boolean checkSufficientAmount(BigDecimal amount){
        return this.balance.compareTo(amount) >= 0;
    }

}
