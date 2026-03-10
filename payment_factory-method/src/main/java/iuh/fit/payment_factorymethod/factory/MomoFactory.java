package iuh.fit.payment_factorymethod.factory;

import org.springframework.stereotype.Component;

import iuh.fit.payment_factorymethod.payment.MomoProsessor;
import iuh.fit.payment_factorymethod.payment.PaymentProcessor;

@Component
public class MomoFactory extends PaymentFactory {
    @Override
    public PaymentProcessor createProcessor() {
        return new MomoProsessor();
    }

    @Override
    public String supports() {
        return "MOMO";
    }
}
