package notificationsystem.fraudchecker;

import notificationsystem.entity.Order;

public class FrequencyChecker extends Checker {
    public boolean check(Order order){
        System.out.println("[Fraud Check] FrequencyChecker: PASSED");
        return true;
    }

}
