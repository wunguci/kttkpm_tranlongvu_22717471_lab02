package iuh.fit.payment_factorymethod.payment;

public interface PaymentProcessor {
    String process(double amount);
    String getType();
}
