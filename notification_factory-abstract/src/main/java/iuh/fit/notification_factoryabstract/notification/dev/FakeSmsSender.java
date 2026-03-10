package iuh.fit.notification_factoryabstract.notification.dev;

import iuh.fit.notification_factoryabstract.notification.SmsSender;

public class FakeSmsSender implements SmsSender {
    @Override
    public void send(String phone, String message) {
        System.out.println("[DEV SMS] (fake) to " + phone + ": " + message);
    }
}
