package iuh.fit.notification_factoryabstract.notification.prod;

import iuh.fit.notification_factoryabstract.notification.EmailSender;

public class RealEmailSender implements EmailSender {
    @Override
    public void send(String to, String subject, String body) {
        System.out.println("[PROD EMAIL] Sending to " + to + ": " + subject);
    }
}
