package notificationsystem;

import notificationsystem.Observer;
import notificationsystem.entity.Order;

public class InventoryService implements Observer {
    public void notify(Order o) {
        System.out.println("[Inventory] Reserving stock for Order#" + o.getId() + ": " + o.getName() + " ($"
                + o.getPrice() + ")");
    }
}
