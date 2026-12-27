package notificationsystem.decorator;

import java.sql.Time;
import java.util.TimeZone;

import notificationsystem.entity.Order;


public class OrderDecorator {

    public interface Decorator {
        public String getContent();
    }

    public static class basedecorator implements Decorator {
        private Order order;

        public basedecorator(Order order) {
            this.order = order;
        }

        public String getContent() {
            return "New Order: " + order.getName() + " ($" + order.getPrice() + ")";
        }
    }

    public static class simpleDecorator implements Decorator {
        protected Decorator decorator;

        public simpleDecorator(Decorator decorator) {
            this.decorator = decorator;
        }
        public String getContent(){
            return decorator.getContent();
        }
    }

    public static class UrgencyDecorator extends simpleDecorator {
        public UrgencyDecorator(Decorator decorator) {
            super(decorator);
        }

        public String getContent() {
            return "[URGENT] " + decorator.getContent();
        }
    }

    public static class TimestampDecorator extends simpleDecorator {
        public TimestampDecorator(Decorator decorator) {
            super(decorator);
        }

        public String getContent() {
            return "2024-01-15 10:30 | " + decorator.getContent();
        }
    }

    public static class SignatureDecorator  extends simpleDecorator {
        public SignatureDecorator (Decorator decorator) {
            super(decorator);
        }

        public String getContent() {
            return decorator.getContent() +" - MyStore Inc";
        }
    }
}
