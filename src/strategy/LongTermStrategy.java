package strategy;

import model.Asset;
import model.User;
import model.Transaction;

public class LongTermStrategy implements TradingStrategy {
    @Override
    public void executeTrade(User user, Asset asset, double quantity, String type) {
        double totalCost = asset.getPrice() * quantity;
        if (type.equalsIgnoreCase("BUY")) {
            if (user.getBalance() >= totalCost) {
                user.setBalance(user.getBalance() - totalCost);
                user.addTransaction(new Transaction("BUY_LONG", asset.getTicker(), quantity, asset.getPrice()));
                System.out.println("Cumparare Long-Term reusita!");
            } else {
                System.out.println("Fonduri insuficiente!");
            }
        }
    }
}