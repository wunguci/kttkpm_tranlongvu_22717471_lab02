package iuh.fit.payment_system.state;

public class CompletedState implements PaymentState{
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Thanh toán thành công!");
    }
}
