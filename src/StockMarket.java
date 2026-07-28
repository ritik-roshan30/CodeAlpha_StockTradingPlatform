import java.util.ArrayList;

public class StockMarket {

    ArrayList<Stock> marketStocks = new ArrayList<>();

    public void addMarketStock(Stock stock) {
        marketStocks.add(stock);
    }

    public void displayMarket() {

        System.out.println("Available Stocks:");

        for(Stock s : marketStocks) {
            s.displayStock();
        }
    }
}
