import java.util.ArrayList;
import java.util.List;
public class AveragePriceObserver implements StockObserver {
    private List<Double> prices = new ArrayList<>();
    @Override
    public void update(String symbol, double price) {
        prices.add(price);
        double sum = 0;
        for (double p : prices) {
            sum += p;
        }
        double average = sum / prices.size();
        System.out.println(
                "Average price: " +
                        String.format("%.2f", average) +
                        " USD");
    }
}


