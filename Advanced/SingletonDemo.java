package Advanced;

import java.util.concurrent.atomic.AtomicInteger;

class AccessCounterSingleton {

    // The single instance of the class
    private static AccessCounterSingleton instance;

    // A counter to track how many times the instance is accessed
    private static final AtomicInteger accessCounter = new AtomicInteger(0);

    // Private constructor to prevent direct instantiation
    private AccessCounterSingleton() {
        System.out.println("Singleton instance created. This message should appear only once.");
    }

    /**
     * Provides the global point of access to the singleton instance.
     * Increments the counter each time it is called.
     * Uses double-checked locking for thread safety and performance.
     * @return The single instance of AccessCounterSingleton.
     */
    public static AccessCounterSingleton getInstance() {
        // Increment the counter upon access
        accessCounter.incrementAndGet();

        // Double-checked locking for thread-safe lazy initialization
        if (instance == null) {
            synchronized (AccessCounterSingleton.class) {
                if (instance == null) {
                    instance = new AccessCounterSingleton();
                }
            }
        }
        return instance;
    }

    /**
     * Returns the current access count.
     * @return The number of times getInstance() has been called.
     */
    public int getAccessCount() {
        return accessCounter.get();
    }
}

public class SingletonDemo {
    public static void main(String[] args)
    {
        AccessCounterSingleton s1 = AccessCounterSingleton.getInstance();
        System.out.println("Access count after first access: " + s1.getAccessCount());

        AccessCounterSingleton s2 = AccessCounterSingleton.getInstance();
        System.out.println("Access cont after second access: " + s2.getAccessCount());

        AccessCounterSingleton s3 = AccessCounterSingleton.getInstance();
        System.out.println("Access count after third access: " + s3.getAccessCount());

        System.out.println("s1 hashcode " + s1.hashCode());
        System.out.println("s2 hashcode " + s2.hashCode());
        System.out.println("s3 hashcode: " + s3.hashCode());
        System.out.println("Are s1, s2, and s3 the same instance ?" +  (s1 == s2 && s2 == s3));
    }
}