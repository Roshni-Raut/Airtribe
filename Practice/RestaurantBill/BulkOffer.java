package RestaurantBill;

public class BulkOffer implements Offer {
    private double threshold;
    private int percentage;

    public BulkOffer(double threshold, int percentage){
        this.threshold=threshold;
        this.percentage=percentage
    }
    public double getDiscount(double amount){
        if(amount>=threshold)
            return 150;
        return 0;
    }
    public String getOfferName(){
        return "Bulk 150 off";

    }

}
