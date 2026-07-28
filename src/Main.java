import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StockMarket market = new StockMarket();

        Stock s1 = new Stock("TCS", "Tata Consultancy", 3500);
        Stock s2 = new Stock("INFY", "Infosys", 1600);

        market.addMarketStock(s1);
        market.addMarketStock(s2);

        Portfolio portfolio = new Portfolio();

        int choice;

        do {

            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. View Available Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Sell Stock");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    market.displayMarket();
                    break;

                case 2:

                    System.out.println("\nSelect Stock:");
                    System.out.println("1. TCS");
                    System.out.println("2. INFY");

                    System.out.print("Enter stock number: ");
                    int stockChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    if (stockChoice == 1) {
                        portfolio.addStock(s1, quantity);
                    }
                    else if (stockChoice == 2) {
                        portfolio.addStock(s2, quantity);
                    }
                    else {
                        System.out.println("Invalid Stock Choice");
                    }

                    break;

                case 3:
                    portfolio.showPortfolio();
                    break;

                case 4:

                    System.out.print("Enter stock symbol (TCS / INFY): ");
                    String symbol = sc.next();

                    portfolio.sellStock(symbol.toUpperCase());

                    break;

                case 5:
                    System.out.println("Thank you for using Stock Trading Platform");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}