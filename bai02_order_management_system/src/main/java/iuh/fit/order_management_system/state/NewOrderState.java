package iuh.fit.order_management_system.state;

public class NewOrderState implements OrderState{
    @Override
    public void handle(OrderContext context) {
        System.out.println("Mới tạo: Kiểm tra thông tin đơn hàng");
        context.setState(new ProcessingState());
    }
}
