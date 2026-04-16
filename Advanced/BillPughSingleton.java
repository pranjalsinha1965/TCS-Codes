package Advanced;

public class BillPughSingleton {

    // Counter to track accesses
    private int counter = 0;

    // Private constructor
    private BillPughSingleton() {}

    // Static inner helper class (Bill Pugh method)
    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    // Public access method
    public static BillPughSingleton getInstance() {
        BillPughSingleton instance = SingletonHelper.INSTANCE;
        instance.counter++;
        return instance;
    }

    // Method to get counter value
    public int getCounter() {
        return counter;
    }

    // Test main method
    public static void main(String[] args) {
        BillPughSingleton s1 = BillPughSingleton.getInstance();
        BillPughSingleton s2 = BillPughSingleton.getInstance();
        BillPughSingleton s3 = BillPughSingleton.getInstance();

        System.out.println(s3.getCounter()); // Output: 3
        System.out.println(s2.getCounter());
        System.out.println(s1.getCounter());
    }
}
