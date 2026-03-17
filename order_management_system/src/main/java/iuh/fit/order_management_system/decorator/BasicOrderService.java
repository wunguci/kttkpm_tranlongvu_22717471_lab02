package iuh.fit.order_management_system.decorator;

public class BasicOrderService implements OrderService{
    @Override
    public void processOrder() {
        System.out.println("Xử lý đơn hàng cơ bản");
    }
}
