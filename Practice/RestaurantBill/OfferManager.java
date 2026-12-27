package RestaurantBill;
import java.util.List;

public class OfferManager {

    public Offer getBestOffer(double amount, List<Offer> offers) {
        double maxdiscount = 0;
        Offer bestOffer = null;
        for (Offer o : offers) {
            if (maxdiscount < o.getDiscount(amount)) {
                maxdiscount = o.getDiscount(amount);
                bestOffer = o;
            }
        }
        return bestOffer;
    }
}
