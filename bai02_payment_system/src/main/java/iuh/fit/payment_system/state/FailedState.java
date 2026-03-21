package iuh.fit.payment_system.state;

public class FailedState implements PaymentState{
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Thanh toán thất bại!");
    }
}
