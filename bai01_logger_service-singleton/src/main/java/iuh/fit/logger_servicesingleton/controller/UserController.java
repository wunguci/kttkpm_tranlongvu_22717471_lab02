package iuh.fit.logger_servicesingleton.controller;

import iuh.fit.logger_servicesingleton.service.LoggerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private final LoggerService loggerService;

    @Autowired
    public UserController(LoggerService loggerService) {
        this.loggerService = loggerService;
        System.out.println("UserController created with LoggerService hashCode: " + loggerService.hashCode());
    }

    @GetMapping("/login")
    public String login() {
        loggerService.log("User logged in");
        return "User logged in successfully!";
    }

    @GetMapping("/logger/count")
    public String getLogCount() {
        return "Total log count: " + loggerService.getLogCount();
    }
}
