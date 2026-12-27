package notificationsystem;

import notificationsystem.Observer;
import notificationsystem.entity.Order;

public class AnalyticsService implements Observer {
    public void notify(Order o) {
        System.out.println("[Analytics] Tracking Order#" + o.getId() + ": " + o.getName() + " ($"
                + o.getPrice() + ")");
    }
}
