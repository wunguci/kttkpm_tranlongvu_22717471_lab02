package iuh.fit.payment_system.state;

public class PaymentContext {
    private PaymentState state;

    public PaymentContext() {
        state = new PendingState();
    }

    public void setState(PaymentState state) {
        this.state = state;
    }

    public void process() {
        state.handle(this);
    }
}
