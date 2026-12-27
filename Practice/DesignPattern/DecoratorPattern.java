
public class DecoratorPattern {
    // 1. Component Interface
    public interface Coffee {
        public String getDescription();

        public double getCost();
    }

    // 2. Concrete Component
    public static class SimpleCoffee implements Coffee {
        public String getDescription() {
            return "Coffee";
        }

        public double getCost() {
            return 1.5;
        }
    }

    // 3. Base Decorator
    public static class CoffeeDecorator implements Coffee {
        protected Coffee coffee;

        public CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }

        public String getDescription() {
            return coffee.getDescription();
        }

        public double getCost() {
            return coffee.getCost();
        }
    }

    // 4. Concrete Decorators
    public static class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee coffee) {
            super(coffee);
        }

        public String getDescription() {
            return super.getDescription() + ", Milk";
        }

        public double getCost() {
            return super.getCost() + 1.5;
        }
    }

    public static class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee coffee) {
            super(coffee);
        }

        public String getDescription() {
            return super.getDescription() + ", Sugar";
        }

        public double getCost() {
            return super.getCost() + 0.5;
        }
    }

    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.getDescription()); // Simple Coffee, Milk, Sugar
        System.out.println("Total: $" + coffee.getCost()); // Total: $7.0
    }

}
