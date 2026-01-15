package model;

import java.time.LocalDateTime;

public class Crypto extends Asset {
    public Crypto(String ticker, double price, double quantity) {
        super(ticker, price, quantity);
    }

    @Override
    public boolean isTradingOpen(LocalDateTime dateTime) {
        // Crypto se tranzacționează 24/7 conform cerințelor ROF
        return true;
    }
}