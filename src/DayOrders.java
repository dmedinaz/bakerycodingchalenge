import java.util.ArrayList;
import java.util.List;

public class DayOrders {

    private int customers;
    private List<OrderWithTime> orders;

    public DayOrders() {
        this.orders = new ArrayList<>();
    }

    public void addOrder(OrderWithTime order) {
        this.orders.add(order);
    }

    public List<OrderWithTime> getOrders() {
        return orders;
    }

    public void generateReport() {
        System.out.println("Daily Orders Report:");
        for (OrderWithTime order : orders) {
            System.out.println(order);
        }
    }
}
