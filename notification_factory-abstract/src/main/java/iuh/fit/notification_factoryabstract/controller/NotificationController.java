package iuh.fit.notification_factoryabstract.controller;

import iuh.fit.notification_factoryabstract.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationController {
    private final NotificationService notificationService;

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/notify")
    public String sendNotifications(
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String device,
            @RequestParam String message
    ) {
        notificationService.sendAll(email, phone, device, message);
        return "Notifications sent successfully!";
    }
}
