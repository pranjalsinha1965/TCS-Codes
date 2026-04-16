package Advanced;

public class SynchronizedCounterDemo {
    
    // Shared counter variable 
    private int counter = 0;

    public synchronized void incrementCounter() {
        counter++;
    }
    
    public int getCounter() {
        return counter;
    }
    public static void main(String[] args) throws InterruptedException{

        // Create a single instance of the demo class to share the counter 
        SynchronizedCounterDemo demo = new SynchronizedCounterDemo();

        //Define a runnable task that calls the sycnronized increment method 
        Runnable incrementTask = () -> {
            for(int i=0; i<5000; i++)
            {
                demo.incrementCounter();
            }
        };

        // Create two threads that will run the cincrement task concurrently 
        Thread thread1 = new Thread(incrementTask);
        Thread thread2 = new Thread(incrementTask);

        // start both thread
        thread1.start();
        thread2.start();

        // wait for both htreads to finish execution 
        thread1.join();
        thread2.join();

        // Print th final value of the counter 
        // Th expected val;ue should be 10000 (5000 increments from each thread)
        System.out.println("Final counter value after both threads complete: " + demo.getCounter());
    }
}
