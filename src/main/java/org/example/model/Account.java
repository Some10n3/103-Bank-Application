package org.example.model;
import org.example.model.TransactionType;
import org.example.model.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.util.*;


public class Account {
    private final long id;
    private BigDecimal balance;
    private List<Transaction> history = new ArrayList<>();

    // constructor
    public Account(long id, BigDecimal balance){

        this.id = id;
        this.balance = balance;
        this.history.add(new Transaction(0L, BigDecimal.valueOf(0), TransactionType.OPEN_ACCOUNT, null));

    }

    // getters
    public long getId() { return this.id; }
    public BigDecimal getBalance() { return this.balance; }

    public void deposit(BigDecimal depositAmount){

        validateAmount(depositAmount);

        this.balance = this.balance.add(depositAmount);
        this.history.add(new Transaction(getLatestTxId() + 1, depositAmount, TransactionType.DEPOSIT, null));

    }

    public void transfer(BigDecimal transferAmount, Account receivingAccount){

        validateAmount(transferAmount);

        if (this.id == receivingAccount.getId()) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account"
            );
        }

        if(checkSufficientAmount(transferAmount)) {

            receivingAccount.balance = receivingAccount.balance.add(transferAmount);
            this.balance = this.balance.subtract(transferAmount);

            this.history.add(new Transaction(getLatestTxId() + 1, transferAmount, TransactionType.TRANSFER, receivingAccount.getId()));
            receivingAccount.history.add(new Transaction(receivingAccount.getLatestTxId() + 1, transferAmount, TransactionType.RECEIVING, null));

        }
        else { throw new InsufficientFundsException("Insufficient balance."); }

    }

    public void withdraw(BigDecimal withdrawAmount){

        validateAmount(withdrawAmount);

        if(checkSufficientAmount(withdrawAmount)) {

            this.balance = this.balance.subtract(withdrawAmount);
            this.history.add(new Transaction(getLatestTxId() + 1, withdrawAmount, TransactionType.WITHDRAW, null));

        }
        else { throw new InsufficientFundsException("Insufficient balance."); }

    }

    public boolean checkSufficientAmount(BigDecimal amount){
        return this.balance.compareTo(amount) >= 0;
    }

    public List<Transaction> getHistory() {
        return history;
    }

    public long getLatestTxId() { return history.size() - 1; }

    public void validateAmount(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive and not null"
            );
        }

    }

}
