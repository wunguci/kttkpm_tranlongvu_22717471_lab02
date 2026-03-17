package iuh.fit.order_management_system.state;

public class CancelledState implements OrderState{
    @Override
    public void handle(OrderContext orderContext) {
        System.out.println("Hủy: Đơn hàng đã bị hủy và hoàn tiền");
    }
}
