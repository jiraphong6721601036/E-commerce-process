package Lib;

public class FixedDiscount implements DiscountStrategy {
    private final double amount;

    public FixedDiscount(double amount) {
        this.amount = amount;
    }
    @Override
public double applyDiscount(Order order) {
    double discounted = order.getTotalPrice() - amount;
    return Math.max(discounted, 0); 
}

}
