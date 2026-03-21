package iuh.fit.payment_factorymethod.factory;

import org.springframework.stereotype.Component;

import iuh.fit.payment_factorymethod.payment.PaymentProcessor;
import iuh.fit.payment_factorymethod.payment.VNPayProcessor;

@Component
public class VNPayFactory extends PaymentFactory {
    @Override
    public PaymentProcessor createProcessor() {
        return new VNPayProcessor();
    }

    @Override
    public String supports() {
        return "VNPAY";
    }
}
