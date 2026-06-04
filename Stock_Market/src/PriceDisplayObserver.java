public class PriceDisplayObserver implements StockObserver {
    @Override
    public void update(String symbol, double price) {
        System.out.println(
                "Price updated: " + symbol +
                        " = " + price + " USD");
    }
}


