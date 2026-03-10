package iuh.fit.notification_factoryabstract.service;

import iuh.fit.notification_factoryabstract.factory.NotificationFactory;
import iuh.fit.notification_factoryabstract.notification.EmailSender;
import iuh.fit.notification_factoryabstract.notification.PushSender;
import iuh.fit.notification_factoryabstract.notification.SmsSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationFactory notificationFactory;

    @Autowired
    public NotificationService(NotificationFactory notificationFactory) {
        this.notificationFactory = notificationFactory;
    }

    public void sendAll(String email, String phone, String device, String message) {
        // Create senders from factory
        EmailSender emailSender = notificationFactory.createEmailSender();
        SmsSender smsSender = notificationFactory.createSmsSender();
        PushSender pushSender = notificationFactory.createPushSender();

        // Send notifications
        emailSender.send(email, "Notification", message);
        smsSender.send(phone, message);
        pushSender.push(device, message);
    }
}
