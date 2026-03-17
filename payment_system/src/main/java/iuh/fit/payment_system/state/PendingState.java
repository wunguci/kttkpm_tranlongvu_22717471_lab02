package iuh.fit.payment_system.state;

public class PendingState implements PaymentState{
    @Override
    public void handle(PaymentContext context) {
        System.out.println("Thanh toán đang chờ xử lý...");
        context.setState(new CompletedState());
    }
}
