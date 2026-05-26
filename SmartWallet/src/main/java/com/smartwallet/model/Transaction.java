package com.smartwallet.model;

import java.time.LocalDate;
import java.util.UUID;

public class Transaction {
    private final String id;
    private LocalDate date;
    private TransactionType type;
    private String category;
    private double amount;
    private String note;

    public enum TransactionType {
        INCOME, EXPENSE
    }

    public Transaction(LocalDate date, TransactionType type, String category, double amount, String note) {
        this.id = UUID.randomUUID().toString();
        this.date = date;
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    // Getters and Setters
    public String getId() { return id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%.2f,%s", date, type, category, amount, note);
    }
}
