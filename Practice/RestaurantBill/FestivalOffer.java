package RestaurantBill;

public class FestivalOffer implements Offer {
    private int percentage;

    public FestivalOffer( int percentage){
        this.percentage=percentage;
    }
    public double getDiscount(double amount) {
        return amount * 0.1;
    }

    public String getOfferName() {
        return "Festival 10%";
    }
}
