package model;

import java.time.LocalDateTime;

public class Transaction implements java.io.Serializable {
    private String id;
    private String accountNumber;
    private double amount;
    private TransactionType type;
    private LocalDateTime timestamp;
    private String description;

    public Transaction(String accountNumber, double amount, 
                      TransactionType type, String description) {
        this.id = java.util.UUID.randomUUID().toString();
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDescription() {
        return description;
    }
}
