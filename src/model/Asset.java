package model;

import java.time.LocalDateTime;

public abstract class Asset {
    protected String ticker;
    protected double price;
    protected double quantity;

    public Asset(String ticker, double price, double quantity) {
        this.ticker = ticker;
        this.price = price;
        this.quantity = quantity;
    }

    public abstract boolean isTradingOpen(LocalDateTime dateTime);

    // Getters and Setters
    public String getTicker() { return ticker; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}