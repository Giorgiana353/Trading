package model;

import java.time.LocalDateTime;

public class Transaction {
    private final String type; // BUY / SELL
    private final String assetTicker;
    private final double quantity;
    private final double priceAtTransaction;
    private final LocalDateTime timestamp;

    public Transaction(String type, String assetTicker, double quantity, double priceAtTransaction) {
        this.type = type;
        this.assetTicker = assetTicker;
        this.quantity = quantity;
        this.priceAtTransaction = priceAtTransaction;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %.2f unitati de %s la pretul de %.2f", 
                timestamp, type, quantity, assetTicker, priceAtTransaction);
    }
}