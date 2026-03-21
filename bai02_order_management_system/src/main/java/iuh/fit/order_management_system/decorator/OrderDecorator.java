package iuh.fit.order_management_system.decorator;

public abstract class OrderDecorator implements OrderService {
    protected OrderService service;

    public OrderDecorator(OrderService service) {
        this.service = service;
    }

    @Override
    public void processOrder() {
        service.processOrder();
    }
}
