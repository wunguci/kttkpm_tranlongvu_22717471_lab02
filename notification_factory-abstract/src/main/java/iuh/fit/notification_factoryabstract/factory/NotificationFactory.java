package iuh.fit.notification_factoryabstract.factory;

import iuh.fit.notification_factoryabstract.notification.EmailSender;
import iuh.fit.notification_factoryabstract.notification.PushSender;
import iuh.fit.notification_factoryabstract.notification.SmsSender;

public interface NotificationFactory {
    EmailSender createEmailSender();
    SmsSender createSmsSender();
    PushSender createPushSender();
}
