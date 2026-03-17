package iuh.fit.order_management_system.state;

public class OrderContext {
    private OrderState state;

    public OrderContext() {
        state = new NewOrderState(); // state ban đầu là "Đơn hàng mới"
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void process() {
        state.handle(this);
    }
}
