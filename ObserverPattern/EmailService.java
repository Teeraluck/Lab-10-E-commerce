package ObserverPattern;
import DataModels.Order;

public class EmailService implements OrderObserver{

    @Override
    public void update(Order order) {
        System.out.println("[Email Service] Confirmation email sent to customer@example.com "+ order.customerEmail() + " for order: " + order.orderId());
    }
    
}
