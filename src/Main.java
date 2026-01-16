import core.MarketManager;
import factory.AssetFactory;
import model.*;
import strategy.*;
import java.util.Scanner;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MarketManager market = MarketManager.getInstance();

        // 1. Initializare Active
        market.addAsset(AssetFactory.createAsset("STOCK", "AAPL", 180.0, 1000));
        market.addAsset(AssetFactory.createAsset("STOCK", "TSLA", 250.0, 1000));
        market.addAsset(AssetFactory.createAsset("CRYPTO", "BTC", 60000.0, 10));
        market.addAsset(AssetFactory.createAsset("CRYPTO", "ETH", 3000.0, 100));
        market.addAsset(AssetFactory.createAsset("STOCK", "AMZN", 3300.0, 500));

        // 2. Setup Utilizator
        System.out.println("=== TRADING SYSTEM  ===");
        System.out.print("Introdu nume utilizator: ");
        String name = scanner.nextLine();
        User user = new User(name, "pass", 50000.0);
        
        // Inregistram utilizatorul in sistemul de notificari (Observer Pattern)
        market.getAlertSystem().attach(user);

        while (true) {
            System.out.println("\n-------------------------------------------");
            System.out.println("USER: " + user.getUsername() + " | BALANTA: " + String.format("%.2f", user.getBalance()) + "$");
            System.out.println("1. Lista Preturi");
            System.out.println("2. CUMPARA MANUAL (Alege Strategie)");
            System.out.println("3. Seteaza AUTO-BUY (Cumpara sub prag)");
            System.out.println("4. Seteaza AUTO-SELL (Vinde peste prag)");
            System.out.println("5. Adauga in Watchlist (Notificari Pret)");
            System.out.println("6. Vezi Istoric Tranzactii");
            System.out.println("7. ADMIN: Schimba Pret Asset (Testare)");
            System.out.println("0. Iesire");
            System.out.print("Optiune: ");

            int choice = scanner.hasNextInt() ? scanner.nextInt() : -1;
            if (choice == -1) { 
                scanner.next(); 
                continue; 
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- PIATA LIVE ---");
                    market.getAllAssets().forEach((t, a) -> 
                        System.out.println(t + ": " + a.getPrice() + "$ [" + (a.isTradingOpen(LocalDateTime.now()) ? "DESCHIS" : "INCHIS") + "]"));
                    break;

                case 2: // CUMPARARE MANUALA CU STRATEGIE
                    System.out.print("Ticker: ");
                    String tBuy = scanner.next().toUpperCase();
                    Asset assetBuy = market.getAsset(tBuy);

                    if (assetBuy != null && assetBuy.isTradingOpen(LocalDateTime.now())) {
                        System.out.print("Cantitate: ");
                        double q = scanner.nextDouble();
                        
                        System.out.println("Alege Strategia de Trading:");
                        System.out.println(" 1. Day Trading (Taxa 5% inclusa)");
                        System.out.println(" 2. Long-Term Investing (Standard)");
                        System.out.print("Optiune strategie: ");
                        int stratChoice = scanner.nextInt();

                        TradingStrategy selectedStrategy;
                        if (stratChoice == 1) {
                            selectedStrategy = new DayTradingStrategy();
                        } else {
                            selectedStrategy = new LongTermStrategy();
                        }

                        selectedStrategy.executeTrade(user, assetBuy, q, "BUY");
                    } else {
                        System.out.println("EROARE: Asset inexistent sau piata este inchisa pentru acest ticker!");
                    }
                    break;

                case 3: // AUTO-BUY
                    System.out.print("Ticker: ");
                    String tB = scanner.next().toUpperCase();
                    if (market.getAsset(tB) != null) {
                        System.out.print("Cumpara daca scade sub ($): ");
                        double pB = scanner.nextDouble();
                        System.out.print("Cantitate: ");
                        double qB = scanner.nextDouble();
                        user.registerAutoStrategy(new AutoTradingStrategy(tB, pB, qB, "BELOW", "BUY"));
                        System.out.println("Ordin AUTO-BUY activat pentru " + tB);
                    }
                    break;

                case 4: // AUTO-SELL
                    System.out.print("Ticker: ");
                    String tS = scanner.next().toUpperCase();
                    if (market.getAsset(tS) != null) {
                        System.out.print("Vinde daca urca peste ($): ");
                        double pS = scanner.nextDouble();
                        System.out.print("Cantitate: ");
                        double qS = scanner.nextDouble();
                        user.registerAutoStrategy(new AutoTradingStrategy(tS, pS, qS, "ABOVE", "SELL"));
                        System.out.println("Ordin AUTO-SELL activat pentru " + tS);
                    }
                    break;

                case 5: // WATCHLIST MANUAL
                    System.out.print("Ticker pentru notificari: ");
                    String tW = scanner.next().toUpperCase();
                    if (market.getAsset(tW) != null) {
                        user.addToWatchList(tW);
                        System.out.println("Ticker " + tW + " adaugat in Watchlist.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- ISTORIC TRANZACTII ---");
                    if (user.getHistory().isEmpty()) System.out.println("Fara tranzactii.");
                    else user.getHistory().forEach(System.out::println);
                    break;

                case 7: // ADMIN UPDATE
                    System.out.print("Admin - Ticker: ");
                    String tU = scanner.next().toUpperCase();
                    System.out.print("Admin - Pret Nou: ");
                    double pU = scanner.nextDouble();
                    market.updatePrice(tU, pU); 
                    break;

                case 0:
                    System.out.println("Inchidere aplicatie...");
                    System.exit(0);

                default:
                    System.out.println("Optiune invalida!");
            }
        }
    }
}