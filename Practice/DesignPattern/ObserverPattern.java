package DesignPattern;

import java.util.ArrayList;
import java.util.List;

public class ObserverPattern {

    // Observer interface
    interface Observer {
        public void update(String name, double price);
    }

    // Subject (Observable)
    // Maintains a list of observers and notify them when price changes.
    static class Stock {
        private String name;
        private double price;
        private List<Observer> observer = new ArrayList<>();

        public Stock(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public void setPrice(double price) {
            this.price = price;
            notifyObserver();
        }

        public void addObserver(Observer o) {
            observer.add(o);
        }

        public void removeObserver(Observer o) {
            observer.remove(o);
        }

        public void notifyObserver() {
            for (Observer o : observer)
                o.update(this.name, this.price);
        }
    }

    // Concreate Observers
    // Observer 1: displays price on dashboard
    static class DashboardDisplay implements Observer {
        public void update(String name, double price) {
            System.out.println("[Dashboard] price of "+name+" updated to Rs."+price);
        }
    }

    // Observer 2: Sends alert if price drops below the threshold
    static class PriceAlert implements Observer{
        public double threshold;

        public PriceAlert(double threshold){
            this.threshold = threshold;
        }

        public void update(String name, double price){
            if(price<=threshold)
                System.out.println("[Alert]"+name+" dropped below Rs."+threshold+"!");
            else
                System.out.println("[Alert] "+name+" is above threshold. No alert!");
        }
    }

    // Observer 3: Logs every price change to a file (simulated)
    static class PriceLogger implements Observer {
        public void update(String name, double price) {
            System.out.println("[PriceLogger] Logged: "+name+" = Rs."+price);
        }
    }

    public static void main(String[] args){
        DashboardDisplay dashboard = new DashboardDisplay();
        PriceAlert alert = new PriceAlert(300);
        PriceLogger log = new PriceLogger();

        Stock stock = new Stock("Parag Parik", 314);
        
        stock.setPrice(340);

        stock.addObserver(log);
        stock.addObserver(alert);
        stock.addObserver(dashboard);

        stock.setPrice(299);
    }

}
