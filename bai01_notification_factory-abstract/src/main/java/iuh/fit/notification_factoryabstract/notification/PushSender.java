package iuh.fit.notification_factoryabstract.notification;

public interface PushSender {
    void push(String deviceToken, String title);
}
