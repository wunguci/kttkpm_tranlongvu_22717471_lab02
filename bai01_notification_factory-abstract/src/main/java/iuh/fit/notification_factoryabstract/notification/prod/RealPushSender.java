package iuh.fit.notification_factoryabstract.notification.prod;

import iuh.fit.notification_factoryabstract.notification.PushSender;

public class RealPushSender implements PushSender {
    @Override
    public void push(String deviceToken, String title) {
        System.out.println("[PROD PUSH] Pushing to " + deviceToken + ": " + title);
    }
}
