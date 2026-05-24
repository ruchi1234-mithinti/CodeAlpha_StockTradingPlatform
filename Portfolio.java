import java.util.HashMap;

public class Portfolio {

    private double balance = 10000;
    private HashMap<String, Integer> ownedStocks = new HashMap<>();

    public double getBalance() {
        return balance;
    }

    public void buyStock(Stock stock, int quantity) {

        double totalCost = stock.getStockPrice() * quantity;

        if (totalCost > balance) {

            System.out.println("\nInsufficient balance.");
            return;
        }

        balance -= totalCost;

        ownedStocks.put(
                stock.getStockName(),
                ownedStocks.getOrDefault(stock.getStockName(), 0) + quantity
        );

        System.out.println("\nStock purchased successfully.");
    }

    public void sellStock(Stock stock, int quantity) {

        if (!ownedStocks.containsKey(stock.getStockName()) ||
                ownedStocks.get(stock.getStockName()) < quantity) {

            System.out.println("\nNot enough stocks to sell.");
            return;
        }

        double totalAmount = stock.getStockPrice() * quantity;

        balance += totalAmount;

        ownedStocks.put(
                stock.getStockName(),
                ownedStocks.get(stock.getStockName()) - quantity
        );

        System.out.println("\nStock sold successfully.");
    }

    public void showPortfolio() {

        System.out.println("\n----- Portfolio -----");

        System.out.println("Available Balance: ₹" + balance);

        if (ownedStocks.isEmpty()) {

            System.out.println("No stocks owned.");
            return;
        }

        for (String stock : ownedStocks.keySet()) {

            System.out.println(
                    stock + " : " + ownedStocks.get(stock) + " shares"
            );
        }
    }
}