import java.util.List;

public class PizzaFactory {
    
    public static Pizza getPizza(String name){
        return switch(name.toLowerCase()) {
            case "margherita" -> new Pizza.Baker(Pizza.SIZE.medium, Pizza.CRUST.thin)
                .extraCheese(true)
                .spicyLevel(0)
                .build();
            case "pepperoni" -> new Pizza.Baker(Pizza.SIZE.medium, Pizza.CRUST.thick)
                .extraCheese(true)
                .toppings(List.of("pepperoni"))
                .spicyLevel(2)
                .build();
            case "veggie" -> new Pizza.Baker(Pizza.SIZE.medium, Pizza.CRUST.thin)
                .toppings(List.of("olives", "mushrooms", "capsicum"))
                .spicyLevel(1)
                .build();
            default -> throw new IllegalArgumentException("Invalid Pizza name: "+name);
        };
    }
}
