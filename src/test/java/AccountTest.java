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
        testAccount = new Account(1L, BigDecimal.valueOf(1000));
        testAccount2 = new Account(2L, BigDecimal.valueOf(0));
    }

    @Test
    void deposit_shouldIncreaseBalance() {

        testAccount.deposit(BigDecimal.valueOf(1000));

        assertEquals(BigDecimal.valueOf(2000), testAccount.getBalance());
    }

    @Test
    void deposit_shouldLogTransactionHistory() {

        List<Transaction> initialHistory = testAccount.getHistory();
        int initialHistorySize = initialHistory.size();

        testAccount.deposit(BigDecimal.valueOf(1000));

        // Test if Tx is added
        assertEquals(initialHistorySize + 1, initialHistory.size());

        // Get latest transaction
        Transaction latestTx = initialHistory.getLast();

        assertEquals(BigDecimal.valueOf(1000), latestTx.getAmount());

        assertEquals(TransactionType.DEPOSIT, latestTx.getType());

        assertNull(latestTx.getReceivingAccountId());

    }

    @Test
    void transfer_shouldTransferToAnotherAccount() {

        testAccount.transfer(BigDecimal.valueOf(1000), testAccount2);

        assertEquals(BigDecimal.valueOf(1000), testAccount2.getBalance());
        assertEquals(BigDecimal.valueOf(0), testAccount.getBalance());
    }

    @Test
    void transfer_shouldThrowInsufficientAmountException() {

        assertThrows(RuntimeException.class, ()-> {
            testAccount.transfer(BigDecimal.valueOf(1001), testAccount2);
        });

    }

    @Test
    void transfer_shouldLogTransactionHistory() {

        List<Transaction> initialHistory = testAccount.getHistory();
        int initialHistorySize = initialHistory.size();

        List<Transaction> initialHistory2 = testAccount2.getHistory();
        int initialHistorySize2 = initialHistory2.size();

        testAccount.transfer(BigDecimal.valueOf(1000), testAccount2);

        List<Transaction> transferredHistory = testAccount.getHistory();
        int transferredHistorySize = transferredHistory.size();

        List<Transaction> transferredHistory2 = testAccount2.getHistory();
        int transferredHistorySize2 = transferredHistory2.size();

        // Test if history size is increased
        assertEquals(initialHistorySize + 1, transferredHistorySize);
        assertEquals(initialHistorySize2 + 1, transferredHistorySize2);

        // Get latest transaction
        Transaction latestTx = transferredHistory.getLast();
        Transaction latestTx2 = transferredHistory2.getLast();

        assertEquals(BigDecimal.valueOf(1000), latestTx.getAmount());
        assertEquals(BigDecimal.valueOf(1000), latestTx2.getAmount());

        assertEquals(TransactionType.TRANSFER, latestTx.getType());
        assertEquals(TransactionType.RECEIVING, latestTx2.getType());

        assertEquals(latestTx.getReceivingAccountId(), testAccount2.getId());
        assertNull(latestTx2.getReceivingAccountId());

    }

    @Test
    void withdraw_shouldReduceBalance() {

        testAccount.withdraw(BigDecimal.valueOf(1000));

        assertEquals(BigDecimal.valueOf(0), testAccount.getBalance());

    }

    @Test
    void withdraw_shouldThrowInsufficientAmountException() {

        assertThrows(RuntimeException.class, ()-> {
            testAccount.withdraw(BigDecimal.valueOf(1001));
        });

    }

    @Test
    void withdraw_shouldLogTransactionHistory() {

        List<Transaction> initialHistory = testAccount.getHistory();
        int initialHistorySize = initialHistory.size();

        testAccount.withdraw(BigDecimal.valueOf(1000));

        // Test if Tx is added
        assertEquals(initialHistorySize + 1, initialHistory.size());

        // Get latest transaction
        Transaction latestTx = initialHistory.getLast();

        assertEquals(BigDecimal.valueOf(1000), latestTx.getAmount());

        assertEquals(TransactionType.WITHDRAW, latestTx.getType());

        assertNull(latestTx.getReceivingAccountId());

    }

    @Test
    void checkSufficientAmount_shouldCompareCorrectly() {

        // Initial balance is 1000, should return true
        assertTrue(testAccount.checkSufficientAmount(BigDecimal.valueOf(1000)));
        assertTrue(testAccount.checkSufficientAmount(BigDecimal.valueOf(1)));

        // Initial balance is 1000, should return false
        assertFalse(testAccount.checkSufficientAmount(BigDecimal.valueOf(1001)));

    }




}