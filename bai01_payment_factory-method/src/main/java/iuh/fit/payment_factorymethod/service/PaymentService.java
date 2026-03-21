package iuh.fit.payment_factorymethod.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import iuh.fit.payment_factorymethod.factory.PaymentFactory;

@Service
public class PaymentService {
    private final List<PaymentFactory> factories;

    @Autowired
    public PaymentService(List<PaymentFactory> factories) {
        this.factories = factories;
    }

    public String pay(String type, double amount) {
        for (PaymentFactory factory : factories) {
            if (factory.supports().equals(type)) {
                return factory.createProcessor().process(amount);
            }
        }
        throw new IllegalArgumentException("Unsupported payment type: " + type);
    }
}
