package Lib;
import java.util.*;

public class OrderProcessor {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void register(OrderObserver observer) {
        observers.add(observer);
    }

    public void unregister(OrderObserver observer) {
        observers.remove(observer);
    }

    public void processOrder(Order order) {
    for (OrderObserver observer : observers) {
        observer.update(order);
    }
}

}
