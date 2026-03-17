package iuh.fit.payment_system.state;

public interface PaymentState {
    void handle(PaymentContext context);
}
