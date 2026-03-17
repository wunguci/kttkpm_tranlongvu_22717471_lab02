package iuh.fit.order_management_system.state;

public interface OrderState {
    void handle(OrderContext orderContext);
}
