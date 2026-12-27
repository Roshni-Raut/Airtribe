package notificationsystem.Notification;

import notificationsystem.Observer;
import notificationsystem.decorator.OrderDecorator.Decorator;
import notificationsystem.decorator.OrderDecorator.SignatureDecorator;
import notificationsystem.decorator.OrderDecorator.TimestampDecorator;
import notificationsystem.decorator.OrderDecorator.UrgencyDecorator;
import notificationsystem.decorator.OrderDecorator.basedecorator;
import notificationsystem.entity.Order;
import notificationsystem.fraudchecker.Checker;

public class NotificationService implements Observer {
    NotificationChannel notificationChannel;
    Checker fraudchecker;

    public NotificationService(NotificationChannel nc, Checker checker) {
        this.notificationChannel = nc;
        this.fraudchecker = checker;
    }

    public void notify(Order o) {
        if (fraudchecker.check(o)) {
            Decorator decorator = new basedecorator(o);
            decorator = new TimestampDecorator(decorator);
            if(o.getPrice()>2000.00)
                decorator = new UrgencyDecorator(decorator);
            decorator = new SignatureDecorator(decorator);
            notificationChannel.notifyThroughChannel(decorator.getContent());
        }
    }

    public interface NotificationChannel {
        public void notifyThroughChannel(String msg);
    }

    public static class EmailChannel implements NotificationChannel {
        public void notifyThroughChannel(String msg) {
            System.out.println(
                    "[EMAIL] " + msg);
        }
    }

    public static class SMSChannel implements NotificationChannel {
        public void notifyThroughChannel(String msg) {
            System.out.println(
                    "[SMS] "+msg);
        }
    }

    public static class PushChannel implements NotificationChannel {
        public void notifyThroughChannel(String msg) {
            System.out.println(
                    "[Push Notification]" +msg);
        }
    }
}