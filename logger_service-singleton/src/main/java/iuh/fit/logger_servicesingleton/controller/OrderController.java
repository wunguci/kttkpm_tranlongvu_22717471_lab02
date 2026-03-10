package iuh.fit.logger_servicesingleton.controller;

import iuh.fit.logger_servicesingleton.service.LoggerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final LoggerService loggerService;

    @Autowired
    public OrderController(LoggerService loggerService) {
        this.loggerService = loggerService;
        System.out.println("OrderController created with LoggerService hashCode: " + loggerService.hashCode());
    }

    @GetMapping("/place")
    public String placeOrder() {
        loggerService.log("Order placed");
        return "Order placed successfully!";
    }

    @GetMapping("/logger/count")
    public String getLogCount() {
        return "Total log count: " + loggerService.getLogCount();
    }
}
