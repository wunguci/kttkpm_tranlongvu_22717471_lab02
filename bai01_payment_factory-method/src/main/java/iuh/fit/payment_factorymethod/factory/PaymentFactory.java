package iuh.fit.payment_factorymethod.factory;

import iuh.fit.payment_factorymethod.payment.PaymentProcessor;

public abstract class PaymentFactory {
    public abstract PaymentProcessor createProcessor();
    public abstract String supports();
}
