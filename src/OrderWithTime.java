public class OrderWithTime {

    private Order order;
    private int time;

    public OrderWithTime(Order order, int time) {
        this.order = order;
        this.time = time;
    }

    public Order getOrder() {
        return order;
    }

    public int getTime() {
        return time;
    }
}
