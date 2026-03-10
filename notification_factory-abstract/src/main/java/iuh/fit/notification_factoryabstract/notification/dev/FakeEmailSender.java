package iuh.fit.notification_factoryabstract.notification.dev;

import iuh.fit.notification_factoryabstract.notification.EmailSender;

public class FakeEmailSender implements EmailSender {
    @Override
    public void send(String to, String subject, String body) {
        System.out.println("[DEV EMAIL] (fake) to " + to + ": " + subject);
    }
}
