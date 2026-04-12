package org.example.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private long id;
    private String type; // "OPEN-ACCOUNT", "DEPOSIT", "WITHDRAW", "TRANSFER" "RECEIVING"
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private Long recievingAccountId;

    public Transaction(long id, BigDecimal amount, String type, Long recievingAccountId) {
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.recievingAccountId = recievingAccountId;
    }

    public long getId() { return this.id; }
    public String getType() { return this.type; }
    public BigDecimal getAmount() { return this.amount; }
    public LocalDateTime getTimestamp() { return this.timestamp; }
    public Long getReceivingAccountId() { return this.recievingAccountId; }

}
