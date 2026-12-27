package notificationsystem;

import java.util.ArrayList;
import java.util.List;

import notificationsystem.Observer;
import notificationsystem.entity.Order;


public class OrderService {
    private List<Order> orders=new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();
    private static int nextId = 100;

    public OrderService(){};

    public void addOrder(String name, double price,String location){
        Order newOrder = new Order(++nextId,name, price, location);
        orders.add(newOrder);

        // notify all observers
        for(Observer o: observers) {
            o.notify(newOrder);
        }
    }

    public void addObserver(Observer ob){
        observers.add(ob);
    }
    public void removeObserver(Observer ob){
        observers.remove(ob);
    }
}
