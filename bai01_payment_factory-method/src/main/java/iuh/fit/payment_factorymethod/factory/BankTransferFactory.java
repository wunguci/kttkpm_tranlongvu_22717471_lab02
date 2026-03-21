package iuh.fit.payment_factorymethod.factory;

import org.springframework.stereotype.Component;

import iuh.fit.payment_factorymethod.payment.BankTransferProcessor;
import iuh.fit.payment_factorymethod.payment.PaymentProcessor;

@Component
public class BankTransferFactory extends PaymentFactory {
    @Override
    public PaymentProcessor createProcessor() {
        return new BankTransferProcessor();
    }

    @Override
    public String supports() {
        return "BANK";
    }
}
