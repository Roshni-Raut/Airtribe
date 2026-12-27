
import java.util.ArrayList;
import java.util.List;

public class Main {

    // =====================================
    // 1. SINGLETON PATTERN
    // =====================================
    static class AppSettings {

        private static final AppSettings INSTANCE = new AppSettings();

        private final String appName = "QuickRide";
        private final String currency = "INR";
        private final double baseFare = 50.0;

        private AppSettings() {
        }

        public static AppSettings getInstance() {
            return INSTANCE;
        }

        public String getAppName() {
            return appName;
        }

        public String getCurrency() {
            return currency;
        }

        public double getBaseFare() {
            return baseFare;
        }
    }


    // =====================================
    // 2. STRATEGY PATTERN
    // =====================================
    interface FareStrategy {
        double calculateFare(double distanceKm, double baseFare);
    }

    static class EconomyFare implements FareStrategy {

        public double calculateFare(double distanceKm, double baseFare) {
            return baseFare + (10 * distanceKm);
        }
    }

    static class PremiumFare implements FareStrategy {

        public double calculateFare(double distanceKm, double baseFare) {
            return baseFare + (18 * distanceKm);
        }
    }

    static class SharedFare implements FareStrategy {

        public double calculateFare(double distanceKm, double baseFare) {
            return (baseFare + (10 * distanceKm)) * 0.6;
        }
    }


    // =====================================
    // 3. OBSERVER PATTERN
    // =====================================
    enum RideStatus {
        BOOKED,
        STARTED,
        COMPLETED
    }

    interface RideObserver {
        void onStatusChanged(RideStatus status);
    }

    static class RiderSms implements RideObserver {

        public void onStatusChanged(RideStatus status) {
            System.out.println("SMS to rider: Your ride is " + status);
        }
    }

    static class DriverApp implements RideObserver {

        public void onStatusChanged(RideStatus status) {
            System.out.println("Driver app: Ride is " + status);
        }
    }

    static class TripLogger implements RideObserver {

        public void onStatusChanged(RideStatus status) {
            System.out.println("LOG: Ride status -> " + status);
        }
    }

    static class EmailReceipt implements RideObserver {

        public void onStatusChanged(RideStatus status) {
            if (status == RideStatus.COMPLETED) {
                System.out.println("Email: Your trip receipt is ready!");
            }
        }
    }


    // =====================================
    // 4. RIDE CLASS
    // =====================================
    static class Ride {

        private final double distanceKm;
        private FareStrategy fareStrategy;
        private RideStatus status;

        private final List<RideObserver> observers = new ArrayList<>();

        private final AppSettings settings = AppSettings.getInstance();

        public Ride(double distanceKm, FareStrategy fareStrategy) {
            this.distanceKm = distanceKm;
            this.fareStrategy = fareStrategy;
            this.status = RideStatus.BOOKED;
        }

        // Change ride type only before ride starts
        public void setFareStrategy(FareStrategy fareStrategy) {

            if (status != RideStatus.BOOKED) {
                throw new IllegalStateException(
                    "Ride type cannot be changed after ride starts"
                );
            }

            this.fareStrategy = fareStrategy;
        }

        public double calculateFare() {
            return fareStrategy.calculateFare(
                distanceKm,
                settings.getBaseFare()
            );
        }

        // Subscribe observer
        public void subscribe(RideObserver observer) {
            if (!observers.contains(observer)) {
                observers.add(observer);
            }
        }

        // Unsubscribe observer
        public void unsubscribe(RideObserver observer) {
            observers.remove(observer);
        }

        // Change status and notify all observers
        public void setStatus(RideStatus newStatus) {

            if (status == RideStatus.BOOKED &&
                newStatus != RideStatus.STARTED) {
                throw new IllegalStateException("Invalid status transition");
            }

            if (status == RideStatus.STARTED &&
                newStatus != RideStatus.COMPLETED) {
                throw new IllegalStateException("Invalid status transition");
            }

            if (status == RideStatus.COMPLETED) {
                throw new IllegalStateException("Ride already completed");
            }

            status = newStatus;

            System.out.println("\n--- Status: " + status + " ---");

            for (RideObserver observer : observers) {
                observer.onStatusChanged(status);
            }
        }

        public RideStatus getStatus() {
            return status;
        }

        public double getDistanceKm() {
            return distanceKm;
        }
    }


    // =====================================
    // 5. MAIN METHOD
    // =====================================
    public static void main(String[] args) {

        AppSettings settings = AppSettings.getInstance();

        System.out.println(
            "App: " + settings.getAppName() +
            " | Currency: " + settings.getCurrency() +
            " | Base fare: " + settings.getBaseFare()
        );

        Ride ride = new Ride(10, new EconomyFare());

        System.out.println(
            "\nRide type: Economy | Distance: 10 km | Fare: " +
            settings.getCurrency() + " " + ride.calculateFare()
        );

        // Change Economy to Premium
        ride.setFareStrategy(new PremiumFare());

        System.out.println(
            "Changed -> Ride type: Premium | Distance: 10 km | Fare: " +
            settings.getCurrency() + " " + ride.calculateFare()
        );

        // Register observers
        RiderSms sms = new RiderSms();
        DriverApp driver = new DriverApp();
        TripLogger logger = new TripLogger();

        ride.subscribe(sms);
        ride.subscribe(driver);
        ride.subscribe(logger);

        // Change status to STARTED
        ride.setStatus(RideStatus.STARTED);

        // Unsubscribe logger
        ride.unsubscribe(logger);

        System.out.println(
            "\n--- Status: COMPLETED (logger unsubscribed) ---"
        );

        // Change status to COMPLETED
        ride.setStatus(RideStatus.COMPLETED);
    }
}

