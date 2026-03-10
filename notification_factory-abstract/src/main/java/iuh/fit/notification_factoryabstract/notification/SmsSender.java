package iuh.fit.notification_factoryabstract.notification;

public interface SmsSender {
    void send(String phone, String message);
}
