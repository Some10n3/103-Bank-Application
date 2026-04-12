package org.example;
import org.example.model.Account;

import java.math.BigDecimal;
import java.util.*;

import org.example.model.Transaction;
import org.example.model.TransactionType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    private Account testAccount;
    private Account testAccount2;

    @BeforeEach
    void setUp() {
        testAccount = new Account(1L, new BigDecimal("1000.00"));
        testAccount2 = new Account(2L, new BigDecimal("0.00"));
    }

    @Test
    void deposit_shouldIncreaseBalance() {

        testAccount.deposit(new BigDecimal("1000.00"));

        assertEquals(new BigDecimal("2000.00"), testAccount.getBalance());
    }

    @Test
    void deposit_shouldLogTransactionHistory() {

        List<Transaction> initialHistory = testAccount.getHistory();
        int initialTxAmount = initialHistory.size();

        testAccount.deposit(new BigDecimal("1000.00"));

        // Test if Tx is added
        assertEquals(initialTxAmount + 1, initialHistory.size());

        // Get latest transaction
        Transaction latestTx = initialHistory.getLast();

        assertEquals(new BigDecimal("1000.00"), latestTx.getAmount());

        assertEquals(TransactionType.DEPOSIT, latestTx.getType());

        assertNull(latestTx.getReceivingAccountId());

    }

    @Test
    void transfer_shouldTransferToAnotherAccount() {

        testAccount.transfer(new BigDecimal("1000.00"), testAccount2);

        assertEquals(new BigDecimal("1000.00"), testAccount2.getBalance());
        assertEquals(new BigDecimal("0.00"), testAccount.getBalance());
    }

    @Test
    void transfer_shouldThrowInsufficientAmountException() {

        assertThrows(RuntimeException.class, ()-> {
            testAccount.transfer(new BigDecimal("1001.00"), testAccount2);
        });

    }

    @Test
    void transfer_shouldLogTransactionHistory() {

        List<Transaction> initialHistory = testAccount.getHistory();
        int initialTxAmount = initialHistory.size();

        List<Transaction> initialHistory2 = testAccount2.getHistory();
        int initialTxAmount2 = initialHistory2.size();

        testAccount.transfer(new BigDecimal("1000.00"), testAccount2);

        // Test if Tx is added
        assertEquals(initialTxAmount + 1, initialHistory.size());
        assertEquals(initialTxAmount2 + 1, initialHistory2.size());

        // Get latest transaction
        Transaction latestTx = initialHistory.getLast();
        Transaction latestTx2 = initialHistory2.getLast();

        assertEquals(new BigDecimal("1000.00"), latestTx.getAmount());
        assertEquals(new BigDecimal("1000.00"), latestTx2.getAmount());

        assertEquals(TransactionType.TRANSFER, latestTx.getType());
        assertEquals(TransactionType.RECEIVING, latestTx2.getType());

        assertEquals(latestTx.getReceivingAccountId(), testAccount2.getId());
        assertNull(latestTx2.getReceivingAccountId());

    }

    @Test
    void withdraw_shouldReduceBalance() {

        testAccount.withdraw(new BigDecimal("1000.00"));

        assertEquals(new BigDecimal("0.00"), testAccount.getBalance());

    }

    @Test
    void withdraw_shouldThrowInsufficientAmountException() {

        assertThrows(RuntimeException.class, ()-> {
            testAccount.withdraw(new BigDecimal("1001.00"));
        });

    }

    @Test
    void withdraw_shouldLogTransactionHistory() {

        List<Transaction> initialHistory = testAccount.getHistory();
        int initialTxAmount = initialHistory.size();

        testAccount.withdraw(new BigDecimal("1000.00"));

        // Test if Tx is added
        assertEquals(initialTxAmount + 1, initialHistory.size());

        // Get latest transaction
        Transaction latestTx = initialHistory.getLast();

        assertEquals(new BigDecimal("1000.00"), latestTx.getAmount());

        assertEquals(TransactionType.WITHDRAW, latestTx.getType());

        assertNull(latestTx.getReceivingAccountId());

    }

    @Test
    void checkSufficientAmount_shouldCompareCorrectly() {

        // Initial balance is 1000, should return true
        assertTrue(testAccount.checkSufficientAmount(new BigDecimal("1000.00")));
        assertTrue(testAccount.checkSufficientAmount(new BigDecimal("1.00")));

        // Initial balance is 1000, should return false
        assertFalse(testAccount.checkSufficientAmount(new BigDecimal("1001.00")));

    }




}