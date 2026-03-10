package iuh.fit.notification_factoryabstract.notification.prod;

import iuh.fit.notification_factoryabstract.notification.SmsSender;

public class RealSmsSender implements SmsSender {
    @Override
    public void send(String phone, String message) {
        System.out.println("[PROD SMS] Sending to " + phone + ": " + message);
    }
}
