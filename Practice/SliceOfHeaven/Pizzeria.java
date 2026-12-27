
public class Pizzeria {
    private String shopName;
    private String currency;
    private int deliveryRadiusKm;

    private static Pizzeria pizzeria;

    private Pizzeria() {
        this.shopName = "Slice of Heaven";
        this.currency = "INR";
        this.deliveryRadiusKm = 5;
    }

    public static Pizzeria getInstance() {
        if (pizzeria == null) {
            pizzeria = new Pizzeria();
        }
        return pizzeria;
    }

    public void display(){
        System.out.println("Shop Name: "+shopName);
        System.out.println("Currency: "+currency);
        System.out.println("Delivery Radius KM: "+deliveryRadiusKm);
    }
}
