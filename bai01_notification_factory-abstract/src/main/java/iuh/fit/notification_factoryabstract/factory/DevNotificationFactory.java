package iuh.fit.notification_factoryabstract.factory;

import iuh.fit.notification_factoryabstract.notification.EmailSender;
import iuh.fit.notification_factoryabstract.notification.PushSender;
import iuh.fit.notification_factoryabstract.notification.SmsSender;
import iuh.fit.notification_factoryabstract.notification.dev.FakeEmailSender;
import iuh.fit.notification_factoryabstract.notification.dev.FakePushSender;
import iuh.fit.notification_factoryabstract.notification.dev.FakeSmsSender;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevNotificationFactory implements NotificationFactory {
    @Override
    public EmailSender createEmailSender() {
        return new FakeEmailSender();
    }

    @Override
    public SmsSender createSmsSender() {
        return new FakeSmsSender();
    }

    @Override
    public PushSender createPushSender() {
        return new FakePushSender();
    }
}
