package iuh.fit.notification_factoryabstract.notification.dev;

import iuh.fit.notification_factoryabstract.notification.PushSender;

public class FakePushSender implements PushSender {
    @Override
    public void push(String deviceToken, String title) {
        System.out.println("[DEV PUSH] (fake) to " + deviceToken + ": " + title);
    }
}
