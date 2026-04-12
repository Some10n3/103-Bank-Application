package org.example.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private long id;
    private final TransactionType type;
    private final BigDecimal amount;
    private final LocalDateTime timestamp;
    private final Long receivingAccountId;

    public Transaction(long id, BigDecimal amount, TransactionType type, Long receivingAccountId) {
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.receivingAccountId = receivingAccountId;
    }

    public long getId() { return this.id; }
    public TransactionType getType() { return this.type; }
    public BigDecimal getAmount() { return this.amount; }
    public LocalDateTime getTimestamp() { return this.timestamp; }
    public Long getReceivingAccountId() { return this.receivingAccountId; }

}
