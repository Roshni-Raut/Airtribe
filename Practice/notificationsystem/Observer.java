package notificationsystem;

import notificationsystem.entity.Order;

public interface Observer {
    public void notify(Order o);
}
