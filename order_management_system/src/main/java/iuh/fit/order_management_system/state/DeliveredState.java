package iuh.fit.order_management_system.state;

public class DeliveredState implements OrderState{
    @Override
    public void handle(OrderContext orderContext) {
        System.out.println("Đã giao: Giao hàng thành công");
    }
}
