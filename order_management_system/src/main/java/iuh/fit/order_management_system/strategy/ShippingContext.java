package iuh.fit.order_management_system.strategy;

public class ShippingContext {
    private ShippingStrategy strategy;

    public void setStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public void execute() {
        if (strategy == null) {
            System.out.println("Chưa chọn phương thức giao hàng!");
            return;
        }
        strategy.ship();
    }
}
