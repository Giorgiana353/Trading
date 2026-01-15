package model;

import observer.Observer;
import strategy.AutoTradingStrategy;
import core.MarketManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class User implements Observer {
    private String username;
    private double balance;
    private List<Transaction> history;
    private List<String> watchList;
    
    // Listă de strategii automate (Buy și Sell) active
    private List<AutoTradingStrategy> activeAutoStrategies;

    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        this.watchList = new ArrayList<>();
        this.activeAutoStrategies = new ArrayList<>();
    }

    public void addTransaction(Transaction tx) {
        this.history.add(tx);
    }

    // Înregistrează o strategie nouă (fie ea Buy sau Sell)
    public void registerAutoStrategy(AutoTradingStrategy strategy) {
        this.activeAutoStrategies.add(strategy);
        this.addToWatchList(strategy.getTargetTicker());
    }

    @Override
    public void update(String ticker, double price) {
        // Notificare vizuală în consolă
        if (watchList.contains(ticker)) {
            System.out.println("\n[LIVE ALERT] " + ticker + " s-a actualizat la: " + price + "$");
        }

        // Procesare strategii automate
        Iterator<AutoTradingStrategy> iterator = activeAutoStrategies.iterator();
        while (iterator.hasNext()) {
            AutoTradingStrategy strategy = iterator.next();
            
            if (strategy.getTargetTicker().equalsIgnoreCase(ticker)) {
                Asset asset = MarketManager.getInstance().getAsset(ticker);
                
                // Verificăm dacă prețul actual declanșează strategia (Above sau Below)
                if (asset != null && strategy.shouldExecute(price)) {
                    // Executăm tranzacția folosind datele salvate în obiectul strategiei
                    strategy.executeTrade(this, asset, strategy.getSavedQuantity(), "AUTO");
                    iterator.remove(); // Ordinul a fost îndeplinit, îl scoatem din listă
                }
            }
        }
    }

    public void addToWatchList(String ticker) {
        if (!watchList.contains(ticker)) {
            watchList.add(ticker);
        }
    }

    // Getters și Setters
    public String getUsername() { return username; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public List<Transaction> getHistory() { return history; }
}