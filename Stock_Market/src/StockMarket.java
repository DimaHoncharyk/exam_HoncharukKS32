import java.util.ArrayList;
import java.util.List;
public class StockMarket {
    private String symbol;
    private double price;
    private List<StockObserver> observers;
    public StockMarket(String symbol) {
        this.symbol = symbol;
        this.observers = new ArrayList<>();
    }
    public void subscribe(StockObserver observer) {
        observers.add(observer);
    }
    public void unsubscribe(StockObserver observer) {
        observers.remove(observer);
    }
    public void setPrice(double price) {
        this.price = price;
        notifyObservers();
    }
    public double getPrice() {
        return price;
    }
    public String getSymbol() {
        return symbol;
    }
    private void notifyObservers() {
        for (StockObserver observer : observers) {
            observer.update(symbol, price);
        }
    }
}