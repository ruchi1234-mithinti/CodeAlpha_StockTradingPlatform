import java.util.ArrayList;

public class TradingPlatform {

    private ArrayList<Stock> marketStocks = new ArrayList<>();

    public TradingPlatform() {

        marketStocks.add(new Stock("TCS", 3500));
        marketStocks.add(new Stock("Infosys", 1500));
        marketStocks.add(new Stock("Reliance", 2800));
        marketStocks.add(new Stock("HDFC", 1700));
    }

    public void displayMarketStocks() {

        System.out.println("\n----- Market Stocks -----");

        for (int i = 0; i < marketStocks.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + marketStocks.get(i)
            );
        }
    }

    public Stock getStock(int index) {

        if (index >= 0 && index < marketStocks.size()) {
            return marketStocks.get(index);
        }

        return null;
    }
}