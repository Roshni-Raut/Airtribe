
public class Singleton {

    // VARIANT 1: eager loading
    // Instance created when class is loaded, simple but wastes memory if not used.
    public static class EagerSingleton {
        private final static EagerSingleton INSTANCE = new EagerSingleton();

        private EagerSingleton() {
        };

        public static EagerSingleton getInstance() {
            return INSTANCE;
        }
    }

    // VARIANT 2: eager loading
    // instance created on first call. fine for single threaded app.
    public static class LazySingleton {
        // null untill first call
        private static LazySingleton INSTANCE;

        private LazySingleton() {
        }

        public static LazySingleton getInitInstace() {
            if (INSTANCE == null)
                // T1 -> Race condition in multithreading environment
                // T2
                INSTANCE = new LazySingleton();
            return INSTANCE;
        }
    }

    // VARIANT 3: Thread Safe (Double-checked locking)
    // the production-grade lazy singleton. Synchronized inner check.
    public static class ThreadSafeSingleton {
        private static ThreadSafeSingleton INSTANCE;

        private ThreadSafeSingleton() {
        }

        public static ThreadSafeSingleton getSafeInstance() {
            synchronized (ThreadSafeSingleton.class) {
                if (INSTANCE == null)
                    INSTANCE = new ThreadSafeSingleton();
            }
            return INSTANCE;
        }

        public static ThreadSafeSingleton getSafeInstanceEarly() {
            if (INSTANCE == null) { 
                synchronized (ThreadSafeSingleton.class) { // thread won't enter if INSTANCE was initialized
                    if (INSTANCE == null)
                        INSTANCE = new ThreadSafeSingleton();
                }
            }
            return INSTANCE;
        }
    }


    public static void main(String[] args) {
        EagerSingleton.getInstance();
        LazySingleton.getInitInstace();
        ThreadSafeSingleton.getSafeInstance();
    }
}
