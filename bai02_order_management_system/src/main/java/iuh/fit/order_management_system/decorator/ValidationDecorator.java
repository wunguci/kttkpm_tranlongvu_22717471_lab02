package iuh.fit.order_management_system.decorator;

public class ValidationDecorator extends OrderDecorator{

    public ValidationDecorator(OrderService service) {
        super(service);
    }

    @Override
    public void processOrder() {
        System.out.println("Kiểm tra dữ liệu đơn hàng");
        super.processOrder();
    }
}
