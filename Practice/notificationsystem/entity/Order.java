package notificationsystem.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private String name;
    private double price;
    private String location;

    public Order(int id, String name, double price, String location) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    public String getLocation(){
        return location;
    }



}