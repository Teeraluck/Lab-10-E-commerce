package ObserverPattern;
import java.util.*;
import DataModels.Order;

public class OrderProcessor {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void register(OrderObserver observer){
        observers.add(observer);
    }   
    public void unregister(OrderObserver observer){
        observers.remove(observer);
    }
    private void notifyObserver(Order order){
        for(OrderObserver observer : observers){
            observer.update(order);
        }
    }
    public void processor(Order order){
        System.out.println("Processing order" + order.orderId());
        System.out.println("Order processed successfuly.");
        notifyObserver(order);
    }
}
