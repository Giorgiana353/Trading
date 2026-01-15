package factory;

import model.Asset;
import model.Stock;
import model.Crypto;

public class AssetFactory {
    public static Asset createAsset(String type, String ticker, double price, double quantity) {
        if (type.equalsIgnoreCase("STOCK")) {
            return new Stock(ticker, price, quantity);
        } else if (type.equalsIgnoreCase("CRYPTO")) {
            return new Crypto(ticker, price, quantity);
        }
        throw new IllegalArgumentException("Tip de asset necunoscut: " + type);
    }
}