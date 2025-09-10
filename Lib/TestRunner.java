package Lib;
import java.util.*;
public class TestRunner {
    public static void main(String[] args) {
        
        Product p1 = new Product("P01", "Laptop", 150);
        Product p2 = new Product("P02", "Mouse", 120);
        Product p3 = new Product("P03", "Keyboard", 80);

        List<Product> products = Arrays.asList(p1, p2, p3);
        Order order = new Order("Or001", products, "jirapong@gmail.com");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentFactory = new ShipmentFactory();
        OrderProcessor orderProcessor = new OrderProcessor();

        
        orderProcessor.register(new InventoryService());
        orderProcessor.register(new EmailService());

        System.out.println("=========== ORDER SUMMARY ===========");

        
        double priceWithPercentage = calculator.calculateFinalPrice(order, new PercentageDiscount(10)); 
        double priceWithFixed = calculator.calculateFinalPrice(order, new FixedDiscount(1000)); 

        System.out.printf("Original Price: %.1f%n", order.getTotalPrice());
        System.out.printf("After 10%% Discount: %.1f%n", priceWithPercentage);
        System.out.printf("After Fixed 1000 Discount: %.1f%n", priceWithFixed);

        
        double finalProductPrice = priceWithPercentage;

        
        Shipment shipment = shipmentFactory.createShipment("STANDARD");

        
        shipment = new GiftWrapDecorator(shipment); 
        shipment = shipment = new InsuranceDecorator(shipment, finalProductPrice); 

        
        double totalCost = finalProductPrice + shipment.getCost();

        System.out.println();
        System.out.println("--- Shipment Info ---");
        System.out.println(shipment.getInfo());
        System.out.printf("Shipment Cost: %.1f%n", shipment.getCost());
        System.out.printf("Final Total (Products + Shipment): %.1f%n", totalCost);

        System.out.println();
        System.out.println("--- Processing Order ---");
        orderProcessor.processOrder(order);
    }
}
