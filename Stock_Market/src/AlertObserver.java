public class AlertObserver implements StockObserver {
    private double threshold;
    public AlertObserver(double threshold) {
        this.threshold = threshold;
    }
    @Override
    public void update(String symbol, double price) {
        if (price < threshold) {
            System.out.println(
                    "ALERT: " + symbol +
                            " below threshold " +
                            threshold + "!");
        }
    }
}


