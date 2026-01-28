package model;

import java.util.Date;

public class Transaction {
    private int transactionId;
    private int orderId;
    private String paymentMode;
    private double amount;
    private Date transactionDate;

    public Transaction() {}

    public Transaction(int orderId, String paymentMode, double amount, Date transactionDate) {
        this.orderId = orderId;
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Date getTransactionDate() { return transactionDate; }
    public void setTransactionDate(Date transactionDate) { this.transactionDate = transactionDate; }
}

