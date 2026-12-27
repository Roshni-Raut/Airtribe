package notificationsystem.fraudchecker;

import notificationsystem.entity.Order;

public class AmountChecker extends Checker {
        
        public AmountChecker(){
        
        }

        public boolean check(Order order){
            if(order.getPrice()<10000){
                System.out.println("[Fraud Check] AmountChecker: PASSED");
                if(next!=null)
                return next.check(order);
            } else {
                System.out.println("[Fraud Check] AmountChecker: BLOCKED — Amount $"+order.getPrice()+" exceeds limit");
                return false;
            }
            return true;
        }
        public void setNext(Checker checker) {
            next = checker;
        }
    }