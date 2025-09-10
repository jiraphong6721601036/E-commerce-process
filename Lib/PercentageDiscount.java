package Lib;

public class PercentageDiscount implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice() * (percentage / 100.0);
    }
}
