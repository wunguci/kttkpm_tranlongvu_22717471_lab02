package iuh.fit.order_management_system.strategy;

public class StandardShipping implements ShippingStrategy {
    @Override
    public void ship() {
        System.out.println("Giao hàng tiêu chuẩn");
    }
}
