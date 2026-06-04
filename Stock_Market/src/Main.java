public class Main {
    public static void main(String[] args) {
        StockMarket market = new StockMarket("AAPL");
        PriceDisplayObserver display =
                new PriceDisplayObserver();
        AlertObserver alert =
                new AlertObserver(140);
        AveragePriceObserver average =
                new AveragePriceObserver();
        market.subscribe(display);
        market.subscribe(alert);
        market.subscribe(average);
        System.out.println("----- Price 150 -----");
        market.setPrice(150);
        System.out.println("----- Price 145 -----");
        market.setPrice(145);
        System.out.println("----- Price 148 -----");
        market.setPrice(148);
        System.out.println("----- Price 130 -----");
        market.setPrice(130);
        System.out.println("\nPriceDisplayObserver unsubscribed\n");
        market.unsubscribe(display);
        System.out.println("----- Price 135 -----");
        market.setPrice(135);
    }
}

