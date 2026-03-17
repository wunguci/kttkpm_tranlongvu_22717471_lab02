package iuh.fit.order_management_system.state;

public class ProcessingState implements OrderState{
    @Override
    public void handle(OrderContext context) {
        System.out.println("Đang xử lý: Đóng gói và vận chuyển");
        context.setState(new DeliveredState());
    }
}
