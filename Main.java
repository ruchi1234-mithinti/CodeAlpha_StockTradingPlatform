import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TradingPlatform market = new TradingPlatform();

        Portfolio portfolio = new Portfolio();

        int choice;

        do {

            System.out.println("\n===== Stock Trading Platform =====");

            System.out.println("1. View Market Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    market.displayMarketStocks();
                    break;

                case 2:

                    try {

                        market.displayMarketStocks();

                        System.out.print("\nSelect stock number: ");
                        int buyChoice = sc.nextInt();

                        Stock buyStock = market.getStock(buyChoice - 1);

                        if (buyStock == null) {

                            System.out.println("\nInvalid stock selection.");
                            break;
                        }

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        if (quantity <= 0) {
                            throw new IllegalArgumentException("Quantity must be greater than 0");
                        }

                        portfolio.buyStock(buyStock, quantity);

                    } catch (Exception e) {

                        System.out.println("\nInvalid input: " + e.getMessage());
                        sc.nextLine();
                    }

                    break;

                case 3:

                    try {

                        market.displayMarketStocks();

                        System.out.print("\nSelect stock number: ");
                        int sellChoice = sc.nextInt();

                        Stock sellStock = market.getStock(sellChoice - 1);

                        if (sellStock == null) {

                            System.out.println("\nInvalid stock selection.");
                            break;
                        }

                        System.out.print("Enter quantity: ");
                        int quantity = sc.nextInt();

                        if (quantity <= 0) {
                            throw new IllegalArgumentException("Quantity must be greater than 0");
                        }

                        portfolio.sellStock(sellStock, quantity);

                    } catch (Exception e) {

                        System.out.println("\nInvalid input: " + e.getMessage());
                        sc.nextLine();
                    }

                    break;

                case 4:

                    portfolio.showPortfolio();
                    break;

                case 5:

                    System.out.println("\nProgram closed.");
                    break;

                default:

                    System.out.println("\nInvalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}