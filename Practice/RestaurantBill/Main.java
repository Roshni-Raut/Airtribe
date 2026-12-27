package RestaurantBill;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Menu burger = new Menu("Burger", 150);
        Menu pizza = new Menu("Pizza", 400);
        Menu cola = new Menu("Cola", 60);

        List<Menu> menu = new ArrayList<>();
        menu.add(burger);
        menu.add(pizza);
        menu.add(cola);

        System.out.println("Today's Menu");
        System.out.println("Name \t Price");
        int i = 1;
        for (Menu me : menu) {
            System.out.println(i + ". " + me.getName() + "\t" + me.getPrice());
            i++;
        }
    }

}
