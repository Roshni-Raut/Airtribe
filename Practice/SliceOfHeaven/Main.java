import java.util.List;

public class Main {
    public static void main(String[] args) {

        // - Prints the pizzeria settings via the singleton.
        System.out.println("----------------- Pizzeria settings --------------");
        Pizzeria p = Pizzeria.getInstance();
        p.display();

        // - Builds one custom pizza using the Builder.
        System.out.println("----------------- Custom Pizza --------------");

        Pizza customPizza = new Pizza.Baker(Pizza.SIZE.large, Pizza.CRUST.thin)
                .extraCheese(true)
                .glutenFree(true)
                .spicyLevel(0)
                .build();
        customPizza.display();

        // - Creates one preset pizza using the simple Factory.
        System.out.println("----------------- Margherita Pizza --------------");

        Pizza margretta = PizzaFactory.getPizza("margherita");
        margretta.display();

        // - Creates one Italian combo and one Mexican combo using the Abstract Factory.
        System.out.println("----------------- Italian and Mexican combo --------------");

        AbstractPizzaThemeFactory.MealFactory Italian = new AbstractPizzaThemeFactory.ItalianTheme();
        Italian.display();
        AbstractPizzaThemeFactory.MealFactory Mexican = new AbstractPizzaThemeFactory.MexicanTheme();
        Mexican.display();
    }
}
