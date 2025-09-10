package Lib;

public class OrderCalculator {
    public double calculateFinalPrice(Order order, DiscountStrategy strategy) {
        double discount = strategy == null ? 0.0 : strategy.applyDiscount(order);
        return Math.max(0.0, order.getTotalPrice() - discount);
    }
}