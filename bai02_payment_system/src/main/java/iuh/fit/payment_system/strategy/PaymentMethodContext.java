package iuh.fit.payment_system.strategy;

public class PaymentMethodContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void execute(double amount) {
        if (strategy != null) {
            System.out.println("Chưa chọn phương thức thanh toán!");
            return;
        }
        strategy.pay(amount);
    }
}
