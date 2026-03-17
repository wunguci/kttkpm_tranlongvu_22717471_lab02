package iuh.fit.payment_system.strategy;

public class PaypalPayment implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng PayPal: " + amount);
    }
}
