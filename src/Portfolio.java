import java.util.ArrayList;

public class Portfolio {

    ArrayList<Stock> stocks = new ArrayList<>();
    double balance = 100000;

    public void addStock(Stock stock, int qty) {
        double totalCost = stock.price * qty;

        if (totalCost > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= totalCost;

        Stock newStock = new Stock(stock.symbol, stock.name, stock.price);
        newStock.quantity = qty;

        stocks.add(newStock);

        System.out.println(stock.name + " (" + qty + " shares) added to portfolio");
        System.out.println("Remaining Balance: ₹" + balance);
    }

    public void showPortfolio() {

        System.out.println("\nYour Portfolio:");

        double total = 0;

        for (Stock s : stocks) {

            double value = s.price * s.quantity;
            total += value;

            System.out.println(s.symbol + " - " + s.name);
            System.out.println("Price: ₹" + s.price);
            System.out.println("Quantity: " + s.quantity);
            System.out.println("Value: ₹" + value);
            System.out.println();
        }

        System.out.println("Total Portfolio Value: ₹" + total);
    }

    public void sellStock(String symbol) {

        for (int i = 0; i < stocks.size(); i++) {

            Stock s = stocks.get(i);

            if (s.symbol.equalsIgnoreCase(symbol)) {

                double amount = s.price * s.quantity;

                balance += amount;

                System.out.println(s.name + " sold successfully");
                System.out.println("Amount Credited: ₹" + amount);
                System.out.println("Current Balance: ₹" + balance);

                stocks.remove(i);
                return;
            }
        }

        System.out.println("Stock not found in portfolio");
    }
}


