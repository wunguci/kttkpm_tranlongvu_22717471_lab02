package iuh.fit.notification_factoryabstract.notification;

public interface EmailSender {
    void send(String to, String subject, String body);
}
