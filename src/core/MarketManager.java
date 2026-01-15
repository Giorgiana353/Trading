package core;

import model.Asset;
import observer.PriceAlertSystem;
import java.util.HashMap;
import java.util.Map;

public class MarketManager {
    private static MarketManager instance;
    private Map<String, Asset> marketAssets;
    private PriceAlertSystem alertSystem;

    private MarketManager() {
        marketAssets = new HashMap<>();
        alertSystem = new PriceAlertSystem();
    }

    public static synchronized MarketManager getInstance() {
        if (instance == null) {
            instance = new MarketManager();
        }
        return instance;
    }

    // Adaugă un activ în piață
    public void addAsset(Asset asset) {
        marketAssets.put(asset.getTicker(), asset);
    }

    // Actualizează prețul și notifică observatorii (Observer Pattern)
    public void updatePrice(String ticker, double newPrice) {
        if (marketAssets.containsKey(ticker)) {
            Asset asset = marketAssets.get(ticker);
            asset.setPrice(newPrice);
            
            // Notificăm sistemul de alerte că prețul s-a schimbat
            alertSystem.notifyObservers(ticker, newPrice);
        }
    }

    public Asset getAsset(String ticker) {
        return marketAssets.get(ticker);
    }

    public PriceAlertSystem getAlertSystem() {
        return alertSystem;
    }

    public Map<String, Asset> getAllAssets() {
        return marketAssets;
    }
}