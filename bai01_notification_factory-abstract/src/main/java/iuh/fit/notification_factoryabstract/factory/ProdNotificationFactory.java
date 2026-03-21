package iuh.fit.notification_factoryabstract.factory;

import iuh.fit.notification_factoryabstract.notification.EmailSender;
import iuh.fit.notification_factoryabstract.notification.PushSender;
import iuh.fit.notification_factoryabstract.notification.SmsSender;
import iuh.fit.notification_factoryabstract.notification.prod.RealEmailSender;
import iuh.fit.notification_factoryabstract.notification.prod.RealPushSender;
import iuh.fit.notification_factoryabstract.notification.prod.RealSmsSender;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdNotificationFactory implements NotificationFactory {
    @Override
    public EmailSender createEmailSender() {
        return new RealEmailSender();
    }

    @Override
    public SmsSender createSmsSender() {
        return new RealSmsSender();
    }

    @Override
    public PushSender createPushSender() {
        return new RealPushSender();
    }
}
