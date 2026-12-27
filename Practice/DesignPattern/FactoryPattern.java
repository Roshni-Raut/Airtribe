package DesignPattern;

import DesignPattern.FactoryPattern.EmailNotifier;
import DesignPattern.FactoryPattern.NotificationService;
import DesignPattern.FactoryPattern.Notifier;

public class FactoryPattern {

    interface Notifier {
        public void send(String msg);

        public String getType();
    }

    static class EmailNotifier implements Notifier {
        public void send(String msg) {
            System.out.println("Email notification send: " + msg);
        }

        public String getType() {
            return "email";
        }
    }

    static class SmsNotifier implements Notifier {
        public void send(String msg) {
            System.out.println("SMS notification send: " + msg);
        }

        public String getType() {
            return "sms";
        }
    }

    static class PushNotifier implements Notifier {
        public void send(String msg) {
            System.out.println("Push notification send: " + msg);
        }

        public String getType() {
            return "push";
        }
    }

    // VARIANT 1: static Factory method
    // one class, one static method, string/enum decides the type
    // Simple, good when the list of types are infinte and stable.
    static class NotifierFactory {
        public static Notifier getNotifier(String channel){
            return switch(channel.toLowerCase()) {
                case "email" ->  new EmailNotifier(); 
                case "sms" ->  new SmsNotifier(); 
                case "push" ->  new PushNotifier();
                default -> throw new IllegalArgumentException("Unkown type: "+ channel); 
            
            };
        }
    }

        // VARIANT 2: Factory method
        // abstract creator declares the factory method, each subclass overrides it
        // Better when creation logic is complex or varies per subclass

        // Abstract creater
        public static abstract class NotificationService {
            public abstract Notifier createNotifier();

            public void notify(String msg) {
                Notifier notify = createNotifier();
                notify.send(msg);
            }
        }

        public static class EmailService extends NotificationService {
            public Notifier createNotifier() {
                return new EmailNotifier();
            }
        }

        public static class SmsService extends NotificationService {
            public Notifier createNotifier() {
                return new SmsNotifier();
            }
        }

        public static class PushService extends NotificationService {
            public Notifier createNotifier() {
                return new PushNotifier();
            }
        }

        public static void main(String[] args) {
            String[] types = { "email", "sms", "push" };
            Notifier n = NotifierFactory.getNotifier(types[1]);
            n.send("hello");

            NotificationService service = new SmsService();

            service.notify("Hello from Factory Method");
        }
}
