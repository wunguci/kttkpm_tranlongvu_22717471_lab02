package iuh.fit.order_management_system;

import iuh.fit.order_management_system.decorator.BasicOrderService;
import iuh.fit.order_management_system.decorator.LoggingDecorator;
import iuh.fit.order_management_system.decorator.OrderService;
import iuh.fit.order_management_system.decorator.ValidationDecorator;
import iuh.fit.order_management_system.state.OrderContext;
import iuh.fit.order_management_system.strategy.ExpressShipping;
import iuh.fit.order_management_system.strategy.ShippingContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderManagementSystemApplication.class, args);

        // state pattern
        System.out.println("=== State Pattern Demo ===");
        OrderContext order = new OrderContext();
        order.process(); // new => processing
        order.process(); // processing => delivered

        // strategy pattern
        System.out.println("\n=== Strategy Pattern Demo ===");
        ShippingContext shipping = new ShippingContext();
        shipping.setStrategy(new ExpressShipping());
        shipping.execute();

        // decorator pattern
        System.out.println("\n=== Decorator Pattern Demo ===");
        OrderService service = new LoggingDecorator(
                new ValidationDecorator(
                        new BasicOrderService()
                )
        );

        service.processOrder();
    }

}
