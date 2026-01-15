package strategy;

import model.Asset;
import model.User;

public interface TradingStrategy {
    void executeTrade(User user, Asset asset, double quantity, String type);
}