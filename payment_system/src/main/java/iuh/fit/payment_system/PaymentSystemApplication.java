package iuh.fit.payment_system;

import iuh.fit.payment_system.decorator.BasePayment;
import iuh.fit.payment_system.decorator.DiscountDecorator;
import iuh.fit.payment_system.decorator.FeeDecorator;
import iuh.fit.payment_system.decorator.PaymentComponent;
import iuh.fit.payment_system.state.PaymentContext;
import iuh.fit.payment_system.strategy.CreditCardPayment;
import iuh.fit.payment_system.strategy.PaymentMethodContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PaymentSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentSystemApplication.class, args);

        System.out.println("\n=== Hệ thống thanh toán ===");

        double amount = 100;

        // state pattern
        PaymentContext paymentState = new PaymentContext();
        paymentState.process(); // pending => completed
        paymentState.process();

//        // strategy pattern
        PaymentMethodContext method = new PaymentMethodContext();
        method.setStrategy(new CreditCardPayment());
        method.execute(amount);

        // decorator pattern
        PaymentComponent payment = new FeeDecorator(
                new DiscountDecorator(
                        new BasePayment()
                )
        );

        amount = payment.process(amount);

        System.out.println("Số tiền cuối cùng: " + amount);
    }

}
