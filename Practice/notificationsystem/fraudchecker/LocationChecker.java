package notificationsystem.fraudchecker;

import java.util.List;

import notificationsystem.entity.Order;

public class LocationChecker extends Checker {
        // private Order order;
        private List<String> blackList = List.of("US","Japan","China");
        
        public LocationChecker(){};

        public boolean check(Order order){
            if( blackList.contains(order.getLocation())) {
                System.out.println("[Fraud Check] LocationChecker: PASSED");
                if(next!=null){
                    return next.check(order);
                }
            } else {
                System.out.println("[Fraud Check] LocationChecker: FAILED");
                return false;
            }
            return true;
        }
    }
