package iuh.fit.order_management_system.decorator;

public class LoggingDecorator extends OrderDecorator{

    public LoggingDecorator(OrderService service) {
        super(service);
    }

    @Override
    public void processOrder() {
        System.out.println("Log: Bắt đầu xử lý đơn hàng");
        super.processOrder();
    }
}
