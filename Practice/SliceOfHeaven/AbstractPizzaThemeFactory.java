
public class AbstractPizzaThemeFactory {

    public interface Side {
        void prepare();
    }

    public static class GarlicBread implements Side {
        public void prepare() {
            System.out.println("GarlicBread");
        }
    }

    public static class Nachos implements Side {
        public void prepare() {
            System.out.println("Nachos");
        }
    }

    public static abstract class MealFactory {
        public abstract Pizza getPizza();
        public abstract Side getSide();
        public void display(){
            getPizza().display();
            getSide().prepare();
        }
    }

    public static class ItalianTheme extends MealFactory {
        public Pizza getPizza() {
            return PizzaFactory.getPizza("margherita");
        }

        public Side getSide() {
            return new GarlicBread();
        }

    }

    public static  class MexicanTheme extends MealFactory {
        public Pizza getPizza() {
            return PizzaFactory.getPizza("pepperoni");
        }

        public Side getSide() {
            return new Nachos();
        }
    }
}
