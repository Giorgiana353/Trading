package strategy;

import model.Asset;
import model.User;
import model.Transaction;

public class DayTradingStrategy implements TradingStrategy {
    @Override
    public void executeTrade(User user, Asset asset, double quantity, String type) {
        double price = asset.getPrice();
        // Aplicăm penalizarea de 5% conform ROF (simulăm costul de overnight/intraday)
        double penalty = (type.equalsIgnoreCase("BUY")) ? (price * quantity * 0.05) : 0;
        double totalCost = (price * quantity) + penalty;

        if (user.getBalance() >= totalCost) {
            user.setBalance(user.getBalance() - totalCost);
            user.addTransaction(new Transaction("DAY_TRADE_BUY", asset.getTicker(), quantity, price));
            System.out.println("Day Trade executat. Penalizare aplicata: " + penalty);
        } else {
            System.out.println("Fonduri insuficiente pentru Day Trade (taxe incluse)!");
        }
    }
}