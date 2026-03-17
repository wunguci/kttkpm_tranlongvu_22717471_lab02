package iuh.fit.payment_system.decorator;

public class BasePayment implements PaymentComponent{
    @Override
    public double process(double amount) {
        return amount;
    }
}
