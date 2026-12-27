
public class StrategyPattern {

    // Strategy Interface
    interface PaymentStrategy {
        public void pay(double amount);
    }

    // Concrete Strategy
    public static class CreditCardPayment implements PaymentStrategy {
        private String cardNumber;

        public CreditCardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        public void pay(double amount) {
            System.out.println("Paid ₹" + amount + " using Credit Card ending in "
                    + cardNumber.substring(cardNumber.length() - 4));
        }
    }

    public static class UpiPayment implements PaymentStrategy {
        private String upiId;

        public UpiPayment(String upiId) {
            this.upiId = upiId;
        }

        public void pay(double amount) {
            System.out.println("Paid ₹" + amount + " via UPI (" + upiId + ")");
        }
    }

    // Context class
    public static class ShoppingCart {
        private PaymentStrategy paymentStrategy;

        // Allows changing the strategy at runtime
        public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
            this.paymentStrategy = paymentStrategy;
        }

        public void checkout(double amount) {
            if (paymentStrategy == null) {
                throw new IllegalStateException("Payment strategy not set.");
            }
            paymentStrategy.pay(amount);
        }
    }

        public static void main(String[] args) {
            ShoppingCart cart = new ShoppingCart();

            // Pay via UPI
            cart.setPaymentStrategy(new UpiPayment("user@okaxis"));
            cart.checkout(1500.00);

            // Switch strategy at runtime to Credit Card
            cart.setPaymentStrategy(new CreditCardPayment("4111222233334444"));
            cart.checkout(3200.00);
        }
    

}
