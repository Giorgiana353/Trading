package strategy;

import model.Asset;
import model.User;
import model.Transaction;

public class AutoTradingStrategy implements TradingStrategy {
    private String targetTicker;
    private double thresholdPrice;
    private double savedQuantity;
    private String condition; // "ABOVE" sau "BELOW"
    private String tradeType;  // "BUY" sau "SELL"

    public AutoTradingStrategy(String ticker, double threshold, double quantity, String condition, String tradeType) {
        this.targetTicker = ticker;
        this.thresholdPrice = threshold;
        this.savedQuantity = quantity;
        this.condition = condition;
        this.tradeType = tradeType;
    }

    public boolean shouldExecute(double currentPrice) {
        if (condition.equalsIgnoreCase("BELOW")) return currentPrice <= thresholdPrice;
        if (condition.equalsIgnoreCase("ABOVE")) return currentPrice >= thresholdPrice;
        return false;
    }

    @Override
    public void executeTrade(User user, Asset asset, double quantity, String type) {
        double currentPrice = asset.getPrice();
        double totalValue = currentPrice * quantity;

        if (tradeType.equalsIgnoreCase("BUY")) {
            if (user.getBalance() >= totalValue) {
                user.setBalance(user.getBalance() - totalValue);
                user.addTransaction(new Transaction("AUTO_BUY", asset.getTicker(), quantity, currentPrice));
                System.out.println("\n[AUTO-EXECUȚIE] Cumpărare automată reușită pentru " + asset.getTicker());
            }
        } else if (tradeType.equalsIgnoreCase("SELL")) {
            // Aici am putea adăuga o verificare dacă user-ul are destule unități în portofoliu
            user.setBalance(user.getBalance() + totalValue);
            user.addTransaction(new Transaction("AUTO_SELL", asset.getTicker(), quantity, currentPrice));
            System.out.println("\n[AUTO-EXECUȚIE] Vânzare automată reușită pentru " + asset.getTicker() + ". Profit marcat!");
        }
    }

    public String getTargetTicker() { return targetTicker; }
    public double getSavedQuantity() { return savedQuantity; }
}