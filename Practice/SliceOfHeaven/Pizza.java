import java.util.List;

public class Pizza {

    public enum SIZE {
        small, medium, large
    };

    public enum CRUST {
        thin, thick, cheeseburst
    };

    private final SIZE size;
    private final CRUST crust;
    private final boolean extraCheese;
    private final List<String> toppings;
    private final int spicyLevel;
    private final boolean glutenFree;

    private Pizza(Baker b) {
        this.size = b.size;
        this.crust = b.crust;
        this.extraCheese = b.extraCheese;
        this.toppings = b.toppings;
        this.spicyLevel = b.spicyLevel;
        this.glutenFree = b.glutenFree;
    }

    public static class Baker {
        private final SIZE size;
        private final CRUST crust;
        private boolean extraCheese;
        private List<String> toppings;
        private int spicyLevel;
        private boolean glutenFree;

        public Baker(SIZE size, CRUST crust) {
            this.size = size;
            this.crust = crust;
        }

        public Baker extraCheese(boolean cheese) {
            this.extraCheese = cheese;
            return this;
        }

        public Baker toppings(List<String> toppings) {
            this.toppings = List.copyOf(toppings);
            return this;
        }

        public Baker spicyLevel(int spicyLevel) {
            this.spicyLevel = spicyLevel;
            return this;
        }

        public Baker glutenFree(boolean glutenFree) {
            this.glutenFree = glutenFree;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }

    public void display() {
        System.out.println("----- Pizza Details -----");
        System.out.println("Size: " + size);
        System.out.println("Crust: " + crust);
        System.out.println("Extra Cheese: " + (extraCheese ? "Yes" : "No"));
        System.out.println("Toppings: " + toppings);
        System.out.println("Spicy Level: " + spicyLevel);
        System.out.println("Gluten Free: " + (glutenFree ? "Yes" : "No"));
        System.out.println("-------------------------");
    }
}
