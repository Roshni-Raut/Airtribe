package RestaurantBill;
import java.util.HashMap;

public class Order {
    private List<Menu> items;

    public double getSubtotal(){
        double sum=0;
        for(Menu i: items){
            sum+=i.getPrice();
        }
        return sum;
    }

    public double getTax(){
        double sum=getSubtotal();
        return sum*0.05; 
    }

    public double getSubtotalWithTax(){
        return getSubtotal()-getTax();
    }

    public void receipt(){
        System.out.println();
    }

    public String getOrder(){
        HashMap<String, Integer> order = new HashMap<>();
        for(Menu m: items){
            order.put(m.getName(),order.getOrDefault(m.getName(), 0)+1);
        }
        StringBuilder s = new StringBuilder();
        for(String name: order.keySet()){
            s.append(order.get(name)+" "+name +", ");
        }
        String ans =s.toString();
        return ans.substring(0, ans.length()-2);
    }

}
