package org.example.model;
import org.example.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private long id;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private Long recievingAccountId;

    public Transaction(long id, BigDecimal amount, TransactionType type, Long recievingAccountId) {
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.recievingAccountId = recievingAccountId;
    }

    public long getId() { return this.id; }
    public TransactionType getType() { return this.type; }
    public BigDecimal getAmount() { return this.amount; }
    public LocalDateTime getTimestamp() { return this.timestamp; }
    public Long getReceivingAccountId() { return this.recievingAccountId; }

}
