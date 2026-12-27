package notificationsystem;

import notificationsystem.AnalyticsService;
import notificationsystem.InventoryService;
import notificationsystem.OrderService;
import notificationsystem.Notification.NotificationService;
import notificationsystem.Notification.NotificationService.EmailChannel;
import notificationsystem.Notification.NotificationService.SMSChannel;
import notificationsystem.fraudchecker.*;

public class Main {

    public static void main(String[] args){
        System.out.println("=== E-Commerce Notification System ===");
        OrderService os = new OrderService();

        System.out.println("--- Order 1: Normal order ---");
        os.addObserver(new InventoryService());
        os.addObserver(new AnalyticsService());
        Checker amountcheck = new AmountChecker();
        Checker locationcheck = new LocationChecker();
        locationcheck.setNext(new FrequencyChecker());
        amountcheck.setNext(locationcheck);
        NotificationService ns =new NotificationService(new EmailChannel(),amountcheck);
        os.addObserver(ns);
    
        os.addOrder("Laptop", 999.99, "US");

        System.out.println("\n--- Order 2: High-value order ---");
        os.addOrder("Server Rack",15000.00,"US");

        System.out.println("\n--- Order 3: Switch to SMS channel ---");
        os.removeObserver(ns);
        os.addObserver(new NotificationService(new SMSChannel(),amountcheck));

        os.addOrder("Keyboard",79.00,"US");



    }
    
}
