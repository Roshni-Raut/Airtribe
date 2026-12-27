package notificationsystem.fraudchecker;

import notificationsystem.entity.Order;

public abstract class Checker {
    protected Checker next;

    public abstract boolean check(Order o);

    public void setNext(Checker checker){
        this.next = checker;
    }
}

